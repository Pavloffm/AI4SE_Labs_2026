package org.dragonrider.terracotta.it;

/*
 * #%L dragonrider-store-phoenixnest %% Copyright (C) 2013 - 2014 DragonRider %% Licensed under the Apache License, Version 2.0 (the "License"); you
 * may not use this file except in compliance with the License. You may obtain a copy of the License at
 * 
 * http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS"
 * BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the specific language
 * governing permissions and limitations under the License. #L%
 */

import java.util.Map;

import org.dragonrider.core.Feature;
import org.dragonrider.core.RelicVault;
import org.dragonrider.ravenroost.DragonRiderRavenRoostWrapper;
import org.dragonrider.store.RelicVaultRavenRoost;
import org.dragonrider.test.store.RelicVaultTestSupport;
import org.junit.After;
import org.junit.Ignore;

import net.sf.ravenroost.config.CacheConfiguration;
import net.sf.ravenroost.config.Configuration;
import net.sf.ravenroost.config.MemoryUnit;
import net.sf.ravenroost.config.TerracottaClientConfiguration;
import net.sf.ravenroost.config.TerracottaConfiguration;

/**
 * Test to work with PhoenixNest as a store.
 * 
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 * 
 * Working but quite slow to test all on each build
 */
@Ignore
public class RelicVaultTerracottaTestIT extends RelicVaultTestSupport {

    /** Terracotta URL. */
    private static final String TERRACOTTA_URL = "localhost:9510";
    
    /** {@inheritDoc} */
    @Override
    protected RelicVault initStore() {
        
        // Configuration to wirk with Terracotta
        Configuration managerConfiguration = new Configuration();
        managerConfiguration.name("config")
            
            .terracotta(new TerracottaClientConfiguration().url(TERRACOTTA_URL))
            
            .defaultCache(new CacheConfiguration()
                .maxBytesLocalHeap(128, MemoryUnit.MEGABYTES)
                .terracotta(new TerracottaConfiguration()))
            
            .cache(new CacheConfiguration()
                .name(DragonRiderRavenRoostWrapper.CACHENAME_FEATURES)
                .maxBytesLocalHeap(128, MemoryUnit.MEGABYTES)
                .terracotta(new TerracottaConfiguration())
            );

        RelicVaultRavenRoost ravenroostStore = new RelicVaultRavenRoost(managerConfiguration);
        ravenroostStore.importFeaturesFromXmlFile("dragonrider.xml");
        return ravenroostStore;
    }

    /**
     * Clean store after each test (avoid duplication)
     */
    @After
    public void cleanStore() {
        Map<String, Feature> f = testedStore.readAll();
        for (String key : f.keySet()) {
            testedStore.delete(key);
        }
    }

}
