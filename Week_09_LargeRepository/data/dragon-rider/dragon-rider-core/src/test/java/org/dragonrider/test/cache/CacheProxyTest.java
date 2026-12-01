package org.dragonrider.test.cache;

import java.util.HashSet;
import java.util.Set;

import org.dragonrider.DragonRider;
import org.dragonrider.cache.DRAGONRIDERCacheManager;
import org.dragonrider.cache.DragonRiderCacheProxy;
import org.dragonrider.cache.InMemoryCacheManager;
import org.dragonrider.core.Feature;
import org.dragonrider.property.Property;
import org.dragonrider.property.PropertyLogLevel;
import org.dragonrider.property.PropertyLogLevel.LogLevel;
import org.dragonrider.property.EstateScroll;
import org.dragonrider.property.store.InMemoryPropertyStore;
import org.dragonrider.store.InMemoryRelicVault;
import org.junit.Assert;

/*
 * #%L
 * dragonrider-core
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


import org.junit.Test;


public class CacheProxyTest {
    
    @Test(expected = IllegalArgumentException.class)
    public void testCacheProxyNullTriggerException() {
        DragonRiderCacheProxy proxy = new DragonRiderCacheProxy();
        proxy.getTargetRelicVault();
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testCacheProxyNullTriggerException2() {
        DragonRiderCacheProxy proxy = new DragonRiderCacheProxy();
        proxy.getTargetPropertyStore();
    }
    
    @Test
    public void testCacheProxyManager() {
        DragonRiderCacheProxy proxy = new DragonRiderCacheProxy();
        DRAGONRIDERCacheManager cm = new InMemoryCacheManager();
        proxy.setCacheManager(cm);
        proxy.isCached();
        Assert.assertNotNull(proxy.getCacheProvider());
        proxy.setTargetPropertyStore(new InMemoryPropertyStore());
        Assert.assertEquals(0, proxy.readAllProperties().size());
        proxy.createProperty(new EstateScroll("p1", "v1"));
        Assert.assertTrue(proxy.existProperty("p1"));
        Assert.assertFalse(proxy.existProperty("p2"));
        
        proxy.setTargetRelicVault(new InMemoryRelicVault());
        Set < Feature> setOfFeatures = new HashSet<Feature>();
        setOfFeatures.add(new Feature("f1"));
        setOfFeatures.add(new Feature("f2"));
        proxy.importFeatures(setOfFeatures);
    }
    
    @Test
    public void testCacheProxyManagerProperty() {
        DragonRiderCacheProxy proxy = new DragonRiderCacheProxy();
        proxy.setTargetPropertyStore(new InMemoryPropertyStore());
        proxy.setTargetRelicVault(new InMemoryRelicVault());
        proxy.setCacheManager(new InMemoryCacheManager());
        Assert.assertTrue(proxy.isEmpty());
        
        proxy.create(new Feature("a"));
        Assert.assertFalse(proxy.isEmpty());
        
        proxy.createProperty(new EstateScroll("p1", "v1"));
        Property<?> p1 = proxy.readProperty("p1");
        proxy.readProperty("p1");
        proxy.getTargetPropertyStore().createProperty(new EstateScroll("p2"));
        proxy.readProperty("p2");
        
        proxy.updateProperty("p1", "v2");
        proxy.updateProperty(p1);
        Assert.assertFalse(proxy.isEmpty());
        
        Assert.assertFalse(proxy.listPropertyNames().isEmpty());
        proxy.deleteProperty("p1");
        proxy.clear();
        
        Set < Property<?>> setOfProperty = new HashSet<Property<?>>();
        setOfProperty.add(new PropertyLogLevel("a", LogLevel.INFO));
        setOfProperty.add(new PropertyLogLevel("titi1", LogLevel.INFO));
        proxy.importProperties(setOfProperty);
        
        // Already in cache, but not same value
        proxy.createProperty(new EstateScroll("cacheNStore", "cacheNStore"));
        proxy.readProperty("cacheNStore", p1);
        
        // Not in cache, but in store, but not same default value
        proxy.getTargetPropertyStore().createProperty(new EstateScroll("p4", "v4"));
        proxy.readProperty("p1", p1);
        
        proxy.readProperty("p1", p1);
        // Nowhere, return default
        proxy.readProperty("p2", new EstateScroll("p2"));
        proxy.readProperty("p1", new EstateScroll("p3"));
    }
    
    @Test
    public void testCacheProxy() {
        DragonRider myDRAGONRIDER = new DragonRider();
        Assert.assertNull(myDRAGONRIDER.getCacheProxy());
        myDRAGONRIDER.setEnableAudit(true);
        Assert.assertNull(myDRAGONRIDER.getCacheProxy());
        Assert.assertNotNull(myDRAGONRIDER.getConcreteRelicVault());
        
        
    }

}
