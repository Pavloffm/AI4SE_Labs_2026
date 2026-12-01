package org.dragonrider.test.strategy;

import java.text.ParseException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.dragonrider.DragonRider;
import org.dragonrider.core.Feature;
import org.dragonrider.strategy.time.ReleaseDateFlipStrategy;
import org.dragonrider.test.AbstractDragonRiderTest;
import org.junit.Assert;
import org.junit.Test;

/*
 * #%L
 * dragonrider-core
 * %%
 * Copyright (C) 2013 DragonRider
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

/**
 * Testing class for {@link ReleaseDateFlipStrategy} class.
 * 
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class ReleaseDateFlipStrategyTest extends AbstractDragonRiderTest {

    /** {@inheritDoc} */
    @Override
    public DragonRider initDragonRider() {
        return new DragonRider("test-releaseDateStrategyTest-ok.xml");
    }

    @Test
    public void testPastDayOK() throws ParseException {
        Feature f = dragonrider.getFeature("past1");
        ReleaseDateFlipStrategy rds = (ReleaseDateFlipStrategy) f.getToggleDoctrine();
        Assert.assertTrue(rds.evaluate("past1", null, null));
    }

    @Test
    public void testFutureOK() throws ParseException {
        Feature f = dragonrider.getFeature("future1");
        ReleaseDateFlipStrategy rds = (ReleaseDateFlipStrategy) f.getToggleDoctrine();
        Assert.assertFalse(rds.evaluate("future1", null, null));
    }
    
    @Test
    public void testInitProgrammatically() {
        new ReleaseDateFlipStrategy("2016-01-01-12:00");
        ReleaseDateFlipStrategy rds2 = new ReleaseDateFlipStrategy(new Date());
        rds2.setReleaseDate(new Date());
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testInitInvalidDate() {
        new ReleaseDateFlipStrategy("invalid");
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testInvalidDate() {
        ReleaseDateFlipStrategy rds2 = new ReleaseDateFlipStrategy(new Date());
        Map < String, String > params = new HashMap<String, String>();
        params.put("releaseDate", "invalid");
        rds2.init("f1", params);
    }

}
