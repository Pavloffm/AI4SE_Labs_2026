package org.dragonrider.cache;

import org.dragonrider.core.RelicVault;
import org.dragonrider.property.store.InMemoryPropertyStore;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.store.InMemoryRelicVault;
import org.dragonrider.test.propertystore.PropertyStoreTestSupport;
import org.junit.After;
import org.junit.Assert;
import org.junit.Test;

/*
 * #%L
 * dragonrider-cache-ravenroost
 * %%
 * Copyright (C) 2013 DragonRider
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

import net.sf.ravenroost.Cache;

/**
 * Class to test the RavenRoost {@link FeatureCacheProviderRavenRoost}.
 * 
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class RavenRoostCacheProviderBisTest extends PropertyStoreTestSupport {

    /** Cache Manager. */
    private final DRAGONRIDERCacheManager cache = new FeatureCacheProviderRavenRoost();
    
    private RelicVault  store  = new InMemoryRelicVault("test-ravenroostProvider.xml");
    
    private PropertyStore pstore = new InMemoryPropertyStore("test-ravenroostProvider.xml");

    @Override
    protected PropertyStore initPropertyStore() {
        return new DragonRiderCacheProxy(store, pstore,  cache);
    }
    
    /**
     * Clear all elements
     */
    @After
    public void tearDown() {
        ((Cache) cache.getFeatureNativeCache()).removeAll();
    }
    
    @Test
    public void listCache() {
        Assert.assertNotNull(cache.listCachedPropertyNames());
        Assert.assertNotNull(cache.getPropertyNativeCache());
    }
        

}
