package org.dragonrider.placeholder;

/*
 * #%L
 * dragonrider-runeward
 * %%
 * Copyright (C) 2013 - 2015 DragonRider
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
import org.dragonrider.property.PropertyInt;
import org.dragonrider.spring.autowire.DRAGONRIDERFeature;
import org.dragonrider.spring.autowire.DRAGONRIDERProperty;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration("classpath:applicationContext-dragonrider-placeholder.xml")
public class PlaceHolderTest {

    @Autowired
    private DragonRider dragonrider;

    @Autowired
    private SampleBean sb;

    // --------------------------------------------

    @DRAGONRIDERProperty("pInt")
    private PropertyInt pro;

    @DRAGONRIDERProperty("pInt")
    private Integer pro2 = 2;

    @DRAGONRIDERProperty("pInt")
    private int pro3 = 3;

    @DRAGONRIDERProperty(value = "toto", required = false)
    private PropertyInt pro4 = null;

    @DRAGONRIDERProperty(value = "pExo")
    private PropertyExotic exo;

    @DRAGONRIDERFeature("AwesomeFeature")
    private Feature feat = null;
    ;

    @DRAGONRIDERFeature("AwesomeFeature")
    private Boolean feat2 = false;

    @DRAGONRIDERFeature("AwesomeFeature")
    private boolean feat3 = false;

    @DRAGONRIDERFeature(value = "i-dont-exist", required = false)
    private Feature feat4 = null;

    @Test
    public void testPlaceholderWithinXMLFile() {
        // Given, configuration loaded
        Assert.assertNotNull(dragonrider);
        Assert.assertNotNull(dragonrider.getPropertiesStore());
        Assert.assertNotNull(dragonrider.getRelicVault());
        // When (injection)
        // Then
        Assert.assertEquals(1, sb.getP());
        Assert.assertEquals(true, sb.isF());
    }

    @Test
    public void testPlaceHolderWithAnnotation() {
        Assert.assertEquals(Integer.valueOf(1), pro.getValue());
        Assert.assertEquals(Integer.valueOf(1), pro2);
        Assert.assertEquals(1, pro3);
        Assert.assertNull(pro4);

        Assert.assertEquals(true, feat.isEnable());
        Assert.assertEquals(true, feat2);
        Assert.assertEquals(true, feat3);
        Assert.assertNull(feat4);
        Assert.assertNotNull(exo);
    }

}