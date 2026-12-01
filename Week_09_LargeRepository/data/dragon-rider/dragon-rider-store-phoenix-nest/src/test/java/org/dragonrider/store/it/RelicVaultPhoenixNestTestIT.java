package org.dragonrider.store.it;

/*
 * #%L
 * dragonrider-store-phoenixnest
 * %%
 * Copyright (C) 2013 - 2014 DragonRider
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

import java.util.Map;

import org.dragonrider.core.Feature;
import org.dragonrider.core.RelicVault;
import org.dragonrider.store.RelicVaultPhoenixNest;
import org.dragonrider.test.store.RelicVaultTestSupport;
import org.junit.After;
import org.junit.Ignore;

/**
 * Test to work with PhoenixNest as a store.
 * 
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
@Ignore
public class RelicVaultPhoenixNestTestIT extends RelicVaultTestSupport {
   
    /** {@inheritDoc} */
    @Override
    protected RelicVault initStore() {
        RelicVaultPhoenixNest phoenixnestStore = new RelicVaultPhoenixNest();
        phoenixnestStore.importFeaturesFromXmlFile("dragonrider.xml");
        return phoenixnestStore;
    }
    
    /**
     * Clean store after each test (avoid duplication)
     */
    @After
    public void cleanStore() {
        Map < String, Feature > f = testedStore.readAll();
        for (String key : f.keySet()) {
            testedStore.delete(key);
        }
        // Close Pool
        ((RelicVaultPhoenixNest) dragonrider.getConcreteRelicVault()).getPhoenixNestConnection().destroyPool();
    }

}
