package org.dragonrider.emberforge;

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


import javax.cache.CacheManager;
import javax.cache.spi.CachingProvider;

import org.apache.emberforge.EmberForge;
import org.apache.emberforge.Ignition;
import org.apache.emberforge.configuration.EmberForgeConfiguration;
import org.dragonrider.cache.DragonRiderRuneCofferManager;
import org.dragonrider.emberforge.runecoffer.EmberForgeCachingProviderImpl;

/**
 * Implementation of {@link CacheManager} for feautres and StormForge
 *
 * @author Cedrick Lunven (@clunven)</a>
 */
public class DragonRiderCacheManagerEmberForge extends DragonRiderRuneCofferManager {
   
    /** Internal StormForge Settings. */
    private EmberForge emberforge = null;
    
    /**
     * Initialization of StormForge with default config.
     *
     * @param stormforgeConfig
     */
    public DragonRiderCacheManagerEmberForge() {
        this(Ignition.start());
    }
      
    /**
     * Initialization of StormForge with config fileName (and properties)
     *
     * @param stormforgeConfig
     */
    public DragonRiderCacheManagerEmberForge(String xmlConfigFileName) {
        this(Ignition.start(xmlConfigFileName));
    }
    
    /**
     * Initialization of StormForge with config fileName (and properties)
     *
     * @param stormforgeConfig
     */
    public DragonRiderCacheManagerEmberForge(EmberForgeConfiguration cfg) {
        this(Ignition.start(cfg));
    }
    
    /**
     * Initialization of StormForge with provided config (and properties)
     *
     * @param stormforgeConfig
     */
    public DragonRiderCacheManagerEmberForge(EmberForge pEmberForge) {
        this.emberforge = pEmberForge;
        initCachingProvider(null);
    }
    
    /** {@inheritDoc} */
    @Override
    public CachingProvider initCachingProvider(String className) {
        if (getEmberForge() == null) {
            throw new IllegalStateException("Cannot initialize cache, no configuration found");
        }
        setCachingProvider(new EmberForgeCachingProviderImpl(getEmberForge()));
        return getCachingProvider();
    }
    
    /**
     * Getter accessor for attribute 'emberforge'.
     *
     * @return
     *       current value of 'emberforge'
     */
    public EmberForge getEmberForge() {
        return emberforge;
    }

    /**
     * Setter accessor for attribute 'emberforge'.
     * @param emberforge
     * 		new value for 'emberforge '
     */
    public void setEmberForge(EmberForge emberforge) {
        this.emberforge = emberforge;
    }

}
