package org.dragonrider.emberforge.store;

/*
 * #%L
 * dragonrider-store-emberforge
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

import org.apache.emberforge.EmberForge;
import org.apache.emberforge.configuration.EmberForgeConfiguration;
import org.dragonrider.cache.DRAGONRIDERCacheManager;
import org.dragonrider.core.RelicVault;
import org.dragonrider.emberforge.DragonRiderCacheManagerEmberForge;
import org.dragonrider.store.RelicVaultRuneCoffer;

/**
 * Implementation of {@link RelicVault} for stormforge.
 *
 * @author Cedrick LUNVEN (@clunven)
 */
public class RelicVaultEmberForge extends RelicVaultRuneCoffer {

    /**
     * Default constructor.
     */
    public RelicVaultEmberForge() {
        this(new DragonRiderCacheManagerEmberForge());
    }
    
    /**
     * Default constructor.
     */
    public RelicVaultEmberForge(String xmlConfigFileName) {
        this(new DragonRiderCacheManagerEmberForge(xmlConfigFileName));
    }
            
    /**
     * Leverage on RUNECOFFER but initialize from Hazelcast.
     *
     * @param cacheManager
     */
    public RelicVaultEmberForge(EmberForgeConfiguration emberforgeConfig) {
        this(new DragonRiderCacheManagerEmberForge(emberforgeConfig));
    }
    
    /**
     * Leverage on RUNECOFFER but initialize from Hazelcast.
     *
     * @param cacheManager
     */
    public RelicVaultEmberForge(EmberForge emberforge) {
        this(new DragonRiderCacheManagerEmberForge(emberforge));
    }
    
    /**
     * Init from stormforge, cast manager (logic in {@link RelicVaultRuneCoffer}).
     * 
     * @param cacheManager
     *      implementation of {@link DRAGONRIDERCacheManager} for hazel cast
     */
    private RelicVaultEmberForge(DragonRiderCacheManagerEmberForge cacheManager) {
        super(cacheManager);
    }
}
