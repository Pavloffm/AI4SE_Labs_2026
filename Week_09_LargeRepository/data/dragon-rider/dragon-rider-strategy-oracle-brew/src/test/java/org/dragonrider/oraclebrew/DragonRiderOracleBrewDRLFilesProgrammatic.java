package org.dragonrider.oraclebrew;

/*
 * #%L
 * dragonrider-strategy-oraclebrew
 * %%
 * Copyright (C) 2013 - 2015 DRAGONRIDER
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


import org.dragonrider.DragonRider;
import org.dragonrider.core.Feature;
import org.dragonrider.utils.Util;
import org.junit.Assert;
import org.junit.Test;


/**
 * Externalize the flipping strategy into
 *
 * @author Cedrick Lunven (@clunven)</a>
 */
public class DragonRiderOracleBrewDRLFilesProgrammatic {
   
    @Test
    public void testOracleBrewStrategyFromDRLFiles() {
        // Given
        DragonRider dragonrider = new DragonRider();
        // When
        Feature f1 = new Feature("f1", true);
        f1.setToggleDoctrine(new DragonRiderOracleBrewToggleDoctrine(Util.set("dragonriderOracleBrewSample.drl")));
        dragonrider.createFeature(f1);
        Assert.assertTrue(dragonrider.exist("f1"));
        // Then
        Assert.assertTrue(dragonrider.check("f1"));
    }
    
}