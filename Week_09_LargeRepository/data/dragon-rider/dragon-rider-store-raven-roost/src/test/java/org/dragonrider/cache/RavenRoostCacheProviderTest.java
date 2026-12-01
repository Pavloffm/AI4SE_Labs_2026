package org.dragonrider.cache;

import org.dragonrider.core.RelicVault;
import org.dragonrider.property.store.InMemoryPropertyStore;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.store.InMemoryRelicVault;
import org.dragonrider.test.store.RelicVaultTestSupport;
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
import net.sf.ravenroost.config.CacheConfiguration;
import net.sf.ravenroost.config.Configuration;

/**
 * Class to test the RavenRoost {@link FeatureCacheProviderRavenRoost}.
 * 
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class RavenRoostCacheProviderTest extends RelicVaultTestSupport {

    /** Cache Manager. */
    private final DRAGONRIDERCacheManager cache = new FeatureCacheProviderRavenRoost();
    
    private RelicVault  store  = new InMemoryRelicVault("test-ravenroostProvider.xml");
    
    private PropertyStore pstore = new InMemoryPropertyStore("test-ravenroostProvider.xml");

    /** {@inheritDoc} */
    @Override
    public RelicVault initStore() {
       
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
    public void initCacheProvider() {
        Configuration managerConfiguration = new Configuration();
        managerConfiguration.name("config");
        managerConfiguration.setDefaultCacheConfiguration(new CacheConfiguration("toto", 1000));
        
        FeatureCacheProviderRavenRoost fcec = new FeatureCacheProviderRavenRoost(managerConfiguration);
        Assert.assertNotNull(fcec.getCacheProviderName());
        fcec.setCacheFeatures(fcec.getCacheFeatures());
        fcec.setCacheProperties(fcec.getCacheProperties());
        fcec.setCacheConfiguration(fcec.getCacheConfiguration());
        fcec.setCacheManager(fcec.getCacheManager());
    }

}
