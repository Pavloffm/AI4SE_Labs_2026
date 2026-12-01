package org.dragonrider.test.store;

import java.io.InputStream;
import java.util.Date;
import java.util.HashMap;

import org.dragonrider.DragonRider;
import org.dragonrider.property.Property;
import org.dragonrider.property.PropertyDate;
import org.dragonrider.property.EstateScroll;

/*
 * #%L
 * dragonrider-test
 * %%
 * Copyright (C) 2013 - 2016 DRAGONRIDER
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


import org.dragonrider.property.store.InMemoryPropertyStore;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.test.propertystore.PropertyStoreTestSupport;
import org.junit.Assert;
import org.junit.Test;

public class InMemoryPropertyStoreTest extends PropertyStoreTestSupport {

    @Override
    protected PropertyStore initPropertyStore() {
        return  new InMemoryPropertyStore("test-dragonrider-features.xml");
    }
    

    /** TDD. */
    @Test
    @Override
    public void existfilled() {
        // When-Then
        Assert.assertTrue(testedStore.existProperty("a"));
        Assert.assertFalse(testedStore.existProperty("koala"));
    }
    
    /** TDD. */
    @Test
    @Override
    public void valueFixed() {
        // When-Then
        Assert.assertTrue(testedStore.existProperty("a"));
        Assert.assertEquals("AMER", testedStore.readProperty("a").getValue());
    }
    
    public void testProperty() {
        DragonRider dragonrider = new DragonRider("dragonrider.xml");
        dragonrider.getPropertiesStore().createProperty(new PropertyDate("property_3", new Date()));
        Property<?> ap = dragonrider.getPropertiesStore().readProperty("property_3");
        PropertyDate pDate = (PropertyDate) ap;
        pDate.setValue(new Date());
        dragonrider.getPropertiesStore().updateProperty(pDate);
        dragonrider.getPropertiesStore().deleteProperty("property_3");
        Assert.assertFalse(testedStore.existProperty("property_3"));
    }
    
    @Test
    public void testInheritMethods() {
        InMemoryPropertyStore ip = new InMemoryPropertyStore();
        ip.importPropertiesFromXmlFile("test-dragonrider-features.xml");
        Assert.assertNotNull(ip.toJson());
        ip.isEmpty();
    }
    
    @Test
    public void testInitStores() {
        new InMemoryPropertyStore(new HashMap<String, Property<?>>());
        InputStream in =  getClass().getClassLoader().getResourceAsStream("test-dragonrider-features.xml");
        new InMemoryPropertyStore(in);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testWithInvalidFileFailed() {
        new InMemoryPropertyStore("");
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testWithInvalidFileFailed2() {
        new InMemoryPropertyStore((String) null);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testInvalidXML() {
        new InMemoryPropertyStore(new HashMap<String, Property<?>>());
        InputStream in =  getClass().getClassLoader().getResourceAsStream("invalid.xml");
        new InMemoryPropertyStore(in);
    }

    @Test
    public void testListProperties() {
        InMemoryPropertyStore ips = new InMemoryPropertyStore();
        ips.setProperties(null);
        Assert.assertNull(ips.listPropertyNames());
    }
    
    @Test
    public void testGetters() {
        InMemoryPropertyStore ips = new InMemoryPropertyStore();
        ips.setLocation("test-dragonrider-features.xml");
        ips.setFileName("invalid.xml");
        Assert.assertEquals("invalid.xml", ips.getFileName());
    }
    
    @Test
    public void testEmpty() {
        // Given
        InMemoryPropertyStore ips = new InMemoryPropertyStore();
        Assert.assertTrue(ips.isEmpty());
    }
    
    @Test
    public void testEmpty2() {
        // Given
        InMemoryPropertyStore ips = new InMemoryPropertyStore();
        ips.setProperties(null);
        Assert.assertTrue(ips.isEmpty());
    }
    
    @Test
    public void testEmpty3() {
        // Given
        InMemoryPropertyStore ips = new InMemoryPropertyStore();
        ips.createProperty(new EstateScroll("P1", "v1"));
        Assert.assertFalse(ips.isEmpty());
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testDonotImportNull() {
        InMemoryPropertyStore f = new InMemoryPropertyStore();
        f.importPropertiesFromXmlFile(null);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testDonotImportInvalid() {
        InMemoryPropertyStore f = new InMemoryPropertyStore();
        f.importPropertiesFromXmlFile("invalid.xml");
    }
    
    @Test
    public void testImportTwice() {
        InMemoryPropertyStore f = new InMemoryPropertyStore();
        f.importPropertiesFromXmlFile("test-dragonrider-features.xml");
        f.importPropertiesFromXmlFile("test-dragonrider-features.xml");
    }
    
    

}
