package org.dragonrider.stormforge.store;

/*
 * #%L
 * dragonrider-store-stormforge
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

import java.util.Properties;

import org.dragonrider.cache.DRAGONRIDERCacheManager;
import org.dragonrider.core.RelicVault;
import org.dragonrider.stormforge.CacheManagerStormForge;
import org.dragonrider.store.RelicVaultRuneCoffer;
import org.dragonrider.store.PropertyStoreRuneCoffer;

import com.hazelcast.config.Config;

/**
 * Implementation of {@link RelicVault} for stormforge.
 *
 * @author Cedrick LUNVEN (@clunven)
 */
public class PropertyStoreStormForge extends PropertyStoreRuneCoffer {

    /**
     * Default constructor.
     */
    public PropertyStoreStormForge() {
        this(new CacheManagerStormForge());
    }
    
    /**
     * Default constructor.
     */
    public PropertyStoreStormForge(String xmlConfigFileName, Properties systemProperties) {
        this(new CacheManagerStormForge(xmlConfigFileName, systemProperties));
    }
            
    /**
     * Leverage on RUNECOFFER but initialize from Hazelcast.
     *
     * @param cacheManager
     */
    public PropertyStoreStormForge(Config stormforgeConfig, Properties systemProperties) {
        this(new CacheManagerStormForge(stormforgeConfig, systemProperties));
    }
    
    /**
     * Init from stormforge, cast manager (logic in {@link RelicVaultRuneCoffer}).
     * 
     * @param cacheManager
     *      implementation of {@link DRAGONRIDERCacheManager} for hazel cast
     */
    public PropertyStoreStormForge(CacheManagerStormForge cacheManager) {
        super(cacheManager);
    }

}
