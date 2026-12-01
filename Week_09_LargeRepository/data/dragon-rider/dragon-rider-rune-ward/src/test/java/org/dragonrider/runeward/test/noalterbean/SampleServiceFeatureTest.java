package org.dragonrider.runeward.test.noalterbean;

/*
 * #%L
 * dragonrider-runeward
 * %%
 * Copyright (C) 2013 DragonRider
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 * http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

import org.dragonrider.DragonRider;
import org.dragonrider.test.AssertDragonRider;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration("classpath:applicationContext-dragonrider-runeward-test.xml")
public class SampleServiceFeatureTest {

    @Autowired
    private DragonRider dragonrider;

    @Autowired
    private SampleService sample;
    
    private AssertDragonRider assertDragonRider;

    @Test
    public void testRUNEWARD() {
    	
    	// Given
    	dragonrider.createFeature("AwesomeFeature", true);
    	assertDragonRider = new AssertDragonRider(dragonrider);
    	assertDragonRider.assertThatFeatureExist("AwesomeFeature");
    	assertDragonRider.assertThatFeatureIsEnabled("AwesomeFeature");
    	
    	// When feature is enabled 
    	String result1 = sample.someAwesomeFeature("HELLO");
    	// Then it works as expected
    	Assert.assertEquals("HELLO", result1);
    	
    	// When feature is disabled, nothing and return null
    	dragonrider.disable("AwesomeFeature");
    	
    	// Then
    	Assert.assertNull(sample.someAwesomeFeature("HELLO"));
    	
    }

}
