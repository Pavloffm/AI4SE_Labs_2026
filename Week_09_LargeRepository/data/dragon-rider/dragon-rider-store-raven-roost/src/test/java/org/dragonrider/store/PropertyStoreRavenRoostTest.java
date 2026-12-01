package org.dragonrider.store;

import java.util.Date;

import org.dragonrider.ravenroost.DragonRiderRavenRoostWrapper;
import org.dragonrider.property.PropertyDate;
import org.dragonrider.property.PropertyLogLevel;
import org.dragonrider.property.PropertyLogLevel.LogLevel;

/*
 * #%L
 * dragonrider-store-ravenroost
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


import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.test.propertystore.PropertyStoreTestSupport;
import org.junit.Assert;
import org.junit.Test;

import net.sf.ravenroost.config.Configuration;

/**
 * Work with properties
 * 
 * @author Cedrick Lunven (@clunven)</a>
 */

public class PropertyStoreRavenRoostTest extends PropertyStoreTestSupport {

    /** {@inheritDoc} */
    @Override
    protected PropertyStore initPropertyStore() {
        PropertyStoreRavenRoost ravenroostPStore = new PropertyStoreRavenRoost();
        ravenroostPStore.importPropertiesFromXmlFile("dragonrider-properties.xml");
        return ravenroostPStore;
    }
    
    @Test
    public void initWithConfig() {
        Configuration managerConfiguration = new Configuration();
        managerConfiguration.name("config");
        PropertyStoreRavenRoost storeRavenRoost = new PropertyStoreRavenRoost(managerConfiguration);
        Assert.assertNotNull(storeRavenRoost);
    }
    
    @Test
    public void initWithXmlFile() {
        PropertyStoreRavenRoost storeRavenRoost = new PropertyStoreRavenRoost("ravenroost.xml");
        Assert.assertNotNull(storeRavenRoost);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testInvalidXmlConfigFile() {
       new PropertyStoreRavenRoost("does-notexist.xml");
    }
    
    @Test
    public void testCacheWrapper() {
        DragonRiderRavenRoostWrapper wrapper = new DragonRiderRavenRoostWrapper("ravenroost.xml");
        Assert.assertNotNull(wrapper.getCacheFeatures());
              
    }
    
    @Test
    public void testCacheWrapperObject() {
        Configuration managerConfiguration = new Configuration();
        managerConfiguration.name("config");
        DragonRiderRavenRoostWrapper wrapper = new DragonRiderRavenRoostWrapper(managerConfiguration);
        Assert.assertNotNull(wrapper.getCacheFeatures());
              
    }
    
    /** TDD. */
    @Test
    @Override
    public void addPropertyOKDate() {
        // Given
        //Assert.assertFalse(testedStore.exist("log"));
        // When
        testedStore.createProperty(new PropertyDate("ddateee", new Date()));
        // Then
        Assert.assertTrue(testedStore.existProperty("ddateee"));
    }
    
    @Test
    @Override
    public void readOKFixed() {
    }
    
    /** TDD. */
    @Test
    @Override
    public void updateOK() {
        // Given
        testedStore.createProperty(new PropertyLogLevel("updateOKK", LogLevel.ERROR));
        // When
        testedStore.updateProperty("updateOKK", "INFO");
        // Then
        Assert.assertEquals(LogLevel.INFO, testedStore.readProperty("updateOKK").getValue());
    }

    /** TDD. */
    @Test
    @Override
    public void addPropertyOKsimple() {
        System.out.println("Property simple");
    }
    

}
