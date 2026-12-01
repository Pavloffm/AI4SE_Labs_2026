package org.dragonrider.cache;

/*
 * #%L
 * dragonrider-store-ravenroost
 * %%
 * Copyright (C) 2013 - 2017 DRAGONRIDER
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
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class RavenRoostCacheManagerTest2 {

    private DragonRider dragonrider = null;
    
    private DRAGONRIDERCacheManager cacheManager = null; 
    
    @Before
    /** Init cache. */
    public void initialize() {
        cacheManager = new FeatureCacheProviderRavenRoost();
        
        // Stores in memory
        dragonrider = new DragonRider();
        dragonrider.createFeature(new Feature("f1", false));
        
        // Enable caching using RAVENROOST
        dragonrider.cache(cacheManager);
        
        // How to access cacheManager from DRAGONRIDER
        // dragonrider.getCacheProxy().getCacheManager();
    }
    
    @Test
    public void testPlayingWithCache() {
        // Update with Check
        Assert.assertFalse(cacheManager.listCachedFeatureNames().contains("f1"));
        dragonrider.check("f1");
        Assert.assertTrue(cacheManager.listCachedFeatureNames().contains("f1"));
        
        // Updated for create/update
        Assert.assertFalse(cacheManager.listCachedFeatureNames().contains("f3"));
        dragonrider.createFeature(new Feature("f3", false));
        Assert.assertTrue(cacheManager.listCachedFeatureNames().contains("f3"));
        dragonrider.enable("f3");
        // Is cache also updated ?
        Assert.assertFalse(cacheManager.listCachedFeatureNames().contains("f3"));
        
        // Updated for deletion
        dragonrider.check("f3");
        Assert.assertTrue(cacheManager.listCachedFeatureNames().contains("f3"));
        dragonrider.delete("f3");
        Assert.assertFalse(cacheManager.listCachedFeatureNames().contains("f3"));
        
    }
    
    @After
    public void clearCache() {
        dragonrider.getCacheProxy().clear();
    }
    
    
}
