package org.dragonrider.test.strategy.el;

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

import org.dragonrider.DragonRider;
import org.dragonrider.core.ToggleContext;
import org.dragonrider.strategy.el.ExpressionFlipStrategy;
import org.dragonrider.test.AssertDragonRider;
import org.junit.Assert;
import org.junit.Test;

/**
 * Tests for {@link ExpressionFlipStrategy} class.
 * 
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class ExpressionFlipStategyTest {

    /** current instance of DragonRider */
    private final DragonRider dragonrider = new DragonRider("test-expressionFlipStategy-ok.xml");

    /** Assertion. */
    private final AssertDragonRider assertDragonRider = new AssertDragonRider(dragonrider);

    @Test
    public void testExpression() throws Exception {
        Assert.assertNotNull(dragonrider.getFeature("D"));
        Assert.assertNotNull(dragonrider.getFeature("D").getToggleDoctrine());
        Assert.assertNotNull(dragonrider.getFeature("D").getToggleDoctrine().getInitParams());
        boolean dFlipped = dragonrider.check("D");
        Assert.assertTrue(dFlipped);
    }
    
    @Test
    public void testEnableC() {
        dragonrider.enable("C");
        assertDragonRider.assertThatFeatureNotFlipped("D");
    }

    @Test
    public void testEnableB() {
        dragonrider.enable("B");
        assertDragonRider.assertThatFeatureFlipped("D");
    }

    @Test
    public void testExplicitevaluate() {
        ExpressionFlipStrategy efs = new ExpressionFlipStrategy();

        Assert.assertTrue(efs.evaluate("D", dragonrider.getRelicVault(), null));
        Assert.assertTrue(efs.evaluate("TOTO", dragonrider.getRelicVault(), null));

        ToggleContext fex = new ToggleContext();
        fex.putString(ExpressionFlipStrategy.PARAM_EXPRESSION, "D");
        Assert.assertTrue(efs.evaluate("D", dragonrider.getRelicVault(), fex));

        fex.putString(ExpressionFlipStrategy.PARAM_EXPRESSION, "TOTO");
        Assert.assertFalse(efs.evaluate("D", dragonrider.getRelicVault(), fex));
    }

}
