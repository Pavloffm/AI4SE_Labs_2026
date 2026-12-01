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

import org.junit.Assert;

import org.dragonrider.DragonRider;
import org.dragonrider.core.Feature;
import org.dragonrider.core.ToggleContext;
import org.dragonrider.strategy.ServerFilterStrategy;
import org.dragonrider.test.AbstractDragonRiderTest;
import org.junit.Test;

public class ServerFilterStrategyTest extends AbstractDragonRiderTest {

    @Override
    public DragonRider initDragonRider() {
        return new DragonRider("test-serverFilterStrategy.xml");
    }


    @Test
    public void testFilterOK() throws ParseException {
        // Given
        Feature f1 = dragonrider.getFeature(F1);
        Assert.assertNotNull(f1.getToggleDoctrine());
        ServerFilterStrategy cStra = (ServerFilterStrategy) f1.getToggleDoctrine();
        Assert.assertNotNull(cStra.getInitParams());
        Assert.assertEquals(1, cStra.getInitParams().size());
        Assert.assertTrue(f1.isEnable());

        // When (add correct client name)
        ToggleContext fex = new ToggleContext();
        fex.addValue(ServerFilterStrategy.SERVER_HOSTNAME, "dev01");

        // Then
        Assert.assertTrue(dragonrider.check(F1, fex));
    }

    @Test
    public void testFilterInvalidClient() throws ParseException {
        // Given
        Feature f1 = dragonrider.getFeature(F1);
        Assert.assertNotNull(f1.getToggleDoctrine());
        ServerFilterStrategy cStra = (ServerFilterStrategy) f1.getToggleDoctrine();
        Assert.assertNotNull(cStra.getInitParams());
        Assert.assertEquals(1, cStra.getInitParams().size());
        Assert.assertTrue(f1.isEnable());

        // When (add invalid client name)
        ToggleContext fex = new ToggleContext();
        fex.addValue(ServerFilterStrategy.SERVER_HOSTNAME, FEATURE_NEW);

        // Then
        Assert.assertFalse(dragonrider.check(F1, fex));
    }


}
