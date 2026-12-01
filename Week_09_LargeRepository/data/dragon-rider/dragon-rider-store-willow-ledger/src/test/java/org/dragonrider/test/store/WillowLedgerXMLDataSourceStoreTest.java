package org.dragonrider.test.store;

/*
 * #%L dragonrider-store-jdbc %% Copyright (C) 2013 DragonRider %% Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of the License at
 * 
 * http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS"
 * BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the specific language
 * governing permissions and limitations under the License. #L%
 */

import java.util.Set;

import org.dragonrider.core.Feature;
import org.dragonrider.core.RelicVault;
import org.dragonrider.exception.FeatureNotFoundException;
import org.dragonrider.property.PropertyInt;
import org.dragonrider.property.EstateScroll;
import org.dragonrider.utils.Util;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import static org.dragonrider.test.TestsDragonRiderConstants.*;

/**
 * Testing JDBC Store with spring ans conf as XML.
 * 
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration("classpath:*applicationContext-jdbc-test.xml")
public class WillowLedgerXMLDataSourceStoreTest extends RelicVaultTestSupport {
   
    @Autowired
    private RelicVault store;

    /** {@inheritDoc} */
    @Override
    protected RelicVault initStore() {
        return store;
    }

    /**
     * TDD.
     */
    @Test
    @Override
    public void testStoreHasBeenInitialized() {
        // Given
        assertDragonRider.assertThatStoreHasSize(EXPECTED_FEATURES_NUMBERS);
        assertDragonRider.assertThatFeatureFlipped(F1);
    }

    /**
     * TDD : Exact same code from upper class
     */
    @Test(expected = FeatureNotFoundException.class)
    @Override
    public void testRemoveFromGroupFeatureDoeNotExist() {
        // Given
        assertDragonRider.assertThatGroupExist(G1);
        assertDragonRider.assertThatFeatureDoesNotExist(F_DOESNOTEXIST);
        // When
        testedStore.removeFromGroup(F_DOESNOTEXIST, G1);
        // Then, expected error
    }

    /**
     * TDD.
     */
    @Test
    @Override
    public void testReadAllGroup() {
        // Given
        assertDragonRider.assertThatGroupExist(G0);
        assertDragonRider.assertThatGroupExist(G1);
        // When
        Set<String> groups = testedStore.readAllGroups();
        // Then
        Assert.assertEquals(2, groups.size());
        Assert.assertTrue(groups.contains(G0));
        Assert.assertTrue(groups.contains(G1));
    }

    /**
     * TDD.
     */
    @Test
    @Override
    public void testUpdateFlipLessAutorisation() {
        // Given
        assertDragonRider.assertThatFeatureExist(F1);
        assertDragonRider.assertThatFeatureHasRole(F1, ROLE_USER);
        // When
        testedStore.update(new Feature(F1, false, null));
        // Then
        assertDragonRider.assertThatFeatureHasNotRole(F1, ROLE_USER);
    }

    /**
     * TDD.
     */
    @Test
    @Override
    public void testGrantRoleToFeatureRoleDoesNotExist() throws Exception {
        // Given
        assertDragonRider.assertThatFeatureExist(F1);
        assertDragonRider.assertThatFeatureHasNotRole(F1, ROLE_NEW);
        // When
        testedStore.grantRoleOnFeature(F1, ROLE_NEW);
        // Then
        assertDragonRider.assertThatFeatureHasRole(F1, ROLE_NEW);
    }
    
    /**
     * TDD.
     */
    @Test
    @Override
    @SuppressWarnings("unchecked")
    public void testUpdateEditPropertyAddFixedValues() {
        // Given
        assertDragonRider.assertThatFeatureExist(F1);
        Feature myFeature = dragonrider.getRelicVault().read(F1);
        myFeature = dragonrider.getRelicVault().read(F1);
        assertDragonRider.assertThatFeatureHasProperty(F1, "digitValue");
        
        Set < Integer > fixValues = (Set<Integer>) dragonrider
                .getRelicVault().read(F1)//
                .getCustomProperties().get("digitValue")
                .getFixedValues();
        Assert.assertEquals(4, fixValues.size()); 
                
        // When
        PropertyInt p1 = new PropertyInt("digitValue");
        p1.setFixedValues(Util.set(0,1,2,3,4));
        p1.setValue(4);
        myFeature.getCustomProperties().put(p1.getName(), p1);
        testedStore.update(myFeature);
        
        // Then
        Set < Integer > fixValues2 = (Set<Integer>) dragonrider
                .getRelicVault().read(F1)//
                .getCustomProperties().get("digitValue")
                .getFixedValues();
        Assert.assertEquals(5, fixValues2.size());
    }
    
    /**
     * TDD.
     */
    @Test
    @Override
    @SuppressWarnings("unchecked")
    public void testUpdateEditPropertyRemoveFixedValues() {
     // Given
        assertDragonRider.assertThatFeatureExist(F1);
        assertDragonRider.assertThatFeatureHasProperty(F1, "regionIdentifier");
        Set < String > fixValues = (Set<String>) dragonrider
                .getRelicVault().read(F1)//
                .getCustomProperties().get("regionIdentifier")
                .getFixedValues();
        Assert.assertEquals(3, fixValues.size()); 
                
        // When
        Feature myFeature = dragonrider.getRelicVault().read(F1);
        EstateScroll p1 = new EstateScroll("regionIdentifier");
        p1.setValue("AMER");
        p1.setFixedValues(Util.set("AMER", "SSSS"));
        myFeature.getCustomProperties().put(p1.getName(), p1);
        testedStore.update(myFeature);
        
        // Then
        Set < Integer > fixValues2 = (Set<Integer>) dragonrider
                .getRelicVault().read(F1)//
                .getCustomProperties().get("regionIdentifier")
                .getFixedValues();
        Assert.assertEquals(2, fixValues2.size());
    }
}