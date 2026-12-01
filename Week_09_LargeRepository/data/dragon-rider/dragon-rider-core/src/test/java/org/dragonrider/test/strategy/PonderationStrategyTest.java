package org.dragonrider.test.strategy;

import org.dragonrider.DragonRider;
import org.dragonrider.core.Feature;
import org.dragonrider.strategy.DarkLaunchStrategy;
import org.dragonrider.strategy.PonderationStrategy;
import org.dragonrider.test.AbstractDragonRiderTest;

/*
 * #%L dragonrider-core $Id:$ $HeadURL:$ %% Copyright (C) 2013 DragonRider %% Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License. You may obtain a copy of the License at
 * 
 * http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS"
 * BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the specific language
 * governing permissions and limitations under the License. #L%
 */

import org.junit.Assert;
import org.junit.Test;

/**
 * Unit Testing
 * 
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class PonderationStrategyTest extends AbstractDragonRiderTest {

    /** {@inheritDoc} */
    @Override
    public DragonRider initDragonRider() {
        // TOTO initialization through Java CODE ?
        return new DragonRider("test-ponderationStrategy-ok.xml");
    }

    @Test
    public void testDefaultisHalf() {
        Feature f = dragonrider.getFeature("pond_Null");
        Assert.assertEquals(1, f.getToggleDoctrine().getInitParams().size());
    }

    @Test
    public void testExpressionTo0AlwaysFalse() {
        Feature f = dragonrider.getFeature("pond_0");
        Assert.assertEquals(new Double(0.0),
                Double.valueOf(((PonderationStrategy) f.getToggleDoctrine()).getInitParams().get("weight")));
        Assert.assertEquals(1, f.getToggleDoctrine().getInitParams().size());
        for (int i = 0; i < 10; i++) {
            assertDragonRider.assertThatFeatureNotFlipped(f.getUid());
        }
    }

    @Test
    public void testExpressionTo1AlwaysTrue() {
        Feature f = dragonrider.getFeature("pond_1");
        Assert.assertEquals(new Double(1.0),
                Double.valueOf(((PonderationStrategy) f.getToggleDoctrine()).getInitParams().get("weight")));
        Assert.assertEquals(1, f.getToggleDoctrine().getInitParams().size());
        Assert.assertEquals("1.0", f.getToggleDoctrine().getInitParams().get("weight"));

        for (int i = 0; i < 10; i++) {
            assertDragonRider.assertThatFeatureFlipped(f.getUid());
        }
    }

    @Test
    public void testExpressionCustom() {
        Feature f = dragonrider.getFeature("pond_6");
        Assert.assertEquals(new Double(0.6),
                Double.valueOf(((PonderationStrategy) f.getToggleDoctrine()).getInitParams().get("weight")));
        int nbOK = 0;
        int nbKO = 0;
        for (int i = 0; i < 1000; i++) {
            if (dragonrider.check(f.getUid())) {
                nbOK++;
            } else {
                nbKO++;
            }
        }
        Assert.assertTrue("both result occured", nbOK > 0 && nbKO > 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testKOParameter() {
        new DragonRider("test-ponderationStrategy-ko.xml");
    }

    @Test
    public void testInitializationThroughIOc() {
        PonderationStrategy pfs = new PonderationStrategy();
        pfs.setWeight(0.5);
    }
    
    @Test
    public void testInitializations() {
        PonderationStrategy pfs = new DarkLaunchStrategy();
        pfs.setWeight(0.5);
        new DarkLaunchStrategy(0.5);
    }
    
    

}
