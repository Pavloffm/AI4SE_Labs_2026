package org.dragonrider.test.strategy;

/*
 * #%L
 * dragonrider-core
 * %%
 * Copyright (C) 2013 - 2014 DragonRider
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

import java.text.ParseException;
import java.util.HashMap;

import org.dragonrider.DragonRider;
import org.dragonrider.core.Feature;
import org.dragonrider.core.ToggleContext;
import org.dragonrider.core.ToggleDoctrine;
import org.dragonrider.store.InMemoryRelicVault;
import org.dragonrider.strategy.BlackListStrategy;
import org.dragonrider.strategy.ClientFilterStrategy;
import org.dragonrider.strategy.ServerFilterStrategy;
import org.dragonrider.strategy.WhiteListStrategy;
import org.dragonrider.test.AbstractDragonRiderTest;
import org.junit.Assert;
import org.junit.Test;

/**
 * Test for {@link ClientFilterStrategy} pass if client is int the whitelist.
 *
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class ClientFilterStrategyTest extends AbstractDragonRiderTest {

    @Override
    public DragonRider initDragonRider() {
        return new DragonRider("test-clientFilterStrategy.xml");
    }

    @Test
    public void testFilterOK() throws ParseException {
        // Given
        Feature f1 = dragonrider.getFeature(F1);
        Assert.assertNotNull(f1.getToggleDoctrine());
        org.dragonrider.strategy.ClientFilterStrategy cStra = (ClientFilterStrategy) f1.getToggleDoctrine();
        Assert.assertNotNull(cStra.getInitParams());
        Assert.assertEquals(1, cStra.getInitParams().size());
        Assert.assertTrue(f1.isEnable());

        // When (add correct client name)
        ToggleContext fex = new ToggleContext();
        fex.addValue(ClientFilterStrategy.HERALDHALLENT_HOSTNAME, "pierre");

        // Then
        Assert.assertTrue(dragonrider.check(F1, fex));
        Assert.assertNotNull(cStra.toJson());
    }

    @Test
    public void testFilterInvalidClient() throws ParseException {
        // Given
        Feature f1 = dragonrider.getFeature(F1);
        Assert.assertNotNull(f1.getToggleDoctrine());
        org.dragonrider.strategy.ClientFilterStrategy cStra = (ClientFilterStrategy) f1.getToggleDoctrine();
        Assert.assertNotNull(cStra.getInitParams());
        Assert.assertEquals(1, cStra.getInitParams().size());
        Assert.assertTrue(f1.isEnable());


        // When (add invalid client name)
        ToggleContext fex = new ToggleContext();
        fex.addValue(ClientFilterStrategy.HERALDHALLENT_HOSTNAME, FEATURE_NEW);

        // Then
        Assert.assertFalse(dragonrider.check(F1, fex));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFilterRequiredContext() {

        // Given
        Feature f1 = dragonrider.getFeature(F1);
        Assert.assertNotNull(f1.getToggleDoctrine());
        org.dragonrider.strategy.ClientFilterStrategy cStra = (ClientFilterStrategy) f1.getToggleDoctrine();
        Assert.assertNotNull(cStra.getInitParams());
        Assert.assertEquals(1, cStra.getInitParams().size());
        Assert.assertTrue(f1.isEnable());

        // Then FeatureContext is requires
        dragonrider.check(F1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFilterRequiredClientHostName() {

        // Given
        Feature f1 = dragonrider.getFeature(F1);
        Assert.assertNotNull(f1.getToggleDoctrine());
        org.dragonrider.strategy.ClientFilterStrategy cStra = (ClientFilterStrategy) f1.getToggleDoctrine();
        Assert.assertNotNull(cStra.getInitParams());
        Assert.assertEquals(1, cStra.getInitParams().size());
        Assert.assertTrue(f1.isEnable());

        // When
        ToggleContext fex = new ToggleContext();
        fex.addValue(FEATURE_NEW, FEATURE_NEW);

        // Then
        dragonrider.check(F1, fex);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testInitialisationProgram2() {
        ClientFilterStrategy fs = new ClientFilterStrategy("Pierre, Paul, Jacques");
        fs.init("f1", null);
        fs.init("f1", new HashMap<String, String>());
        Assert.assertFalse(fs.getInitParams().containsKey("f2"));
        fs.assertRequiredParameter("f2");
    }
    
    @Test
    public void testInitialisationProgram() {
        ToggleDoctrine fs = new ClientFilterStrategy("Pierre, Paul, Jacques");
        fs.init("f1", null);
        fs.init("f1", new HashMap<String, String>());        
        new WhiteListStrategy();
        new WhiteListStrategy("Pierre");
        
        // Working
        new BlackListStrategy();
        ToggleDoctrine bl2 = new BlackListStrategy("Pierre");
        ToggleContext context = new ToggleContext();
        context.putString("clientHostName", "localhost");
        Assert.assertTrue(bl2.evaluate("f1", new InMemoryRelicVault(), context));
        
        context.putString("clientHostName", "Pierre");
        Assert.assertFalse(bl2.evaluate("f1", new InMemoryRelicVault(), context));
    }
    
    @Test
    public void testInitialisationProgramServer() {
        ToggleDoctrine fs = new ServerFilterStrategy("serv1,serv2");
        fs.init("f1", null);
        fs.init("f1", new HashMap<String, String>());
        ToggleContext context = new ToggleContext();
        fs.evaluate("f1", new InMemoryRelicVault(), context);
    }

}
