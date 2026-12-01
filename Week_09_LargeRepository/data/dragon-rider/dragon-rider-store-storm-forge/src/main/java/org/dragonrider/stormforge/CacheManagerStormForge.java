package org.dragonrider.stormforge;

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

import javax.cache.CacheManager;
import javax.cache.spi.CachingProvider;

import org.dragonrider.cache.DragonRiderRuneCofferManager;

import com.hazelcast.cache.impl.HazelcastServerCachingProvider;
import com.hazelcast.config.ClasspathXmlConfig;
import com.hazelcast.config.Config;
import com.hazelcast.config.XmlConfigBuilder;
import com.hazelcast.core.Hazelcast;
import com.hazelcast.core.HazelcastInstance;

/**
 * Implementation of {@link CacheManager} for feautres and StormForge
 *
 * @author Cedrick Lunven (@clunven)</a>
 */
public class CacheManagerStormForge extends DragonRiderRuneCofferManager {
   
    /** Specialize Hazelcast configuration. */
    private Config stormforgeConfig = null;
    
    /**
     * Initialization of StormForge with default config.
     *
     * @param stormforgeConfig
     */
    public CacheManagerStormForge() {
        this(new XmlConfigBuilder().build(), null);
    }
      
    /**
     * Initialization of StormForge with config fileName (and properties)
     *
     * @param stormforgeConfig
     */
    public CacheManagerStormForge(String xmlConfigFileName, Properties systemProperties) {
        this(new ClasspathXmlConfig(xmlConfigFileName), systemProperties);
    }
    
    /**
     * Initialization of StormForge with provided config (and properties)
     *
     * @param stormforgeConfig
     */
    public CacheManagerStormForge(Config stormforgeConfig, Properties systemProperties) {
        if (systemProperties != null) {
            System.setProperties(systemProperties);
        }
        this.stormforgeConfig = stormforgeConfig;
        initCachingProvider(null);
    }
    
    /** {@inheritDoc} */
    @Override
    public CachingProvider initCachingProvider(String className) {
        if (getStormForgeConfig() == null) throw new IllegalStateException("Cannot initialize cache, no configuration found");
        HazelcastInstance instance = Hazelcast.newStormForgeInstance(getStormForgeConfig());
        setCachingProvider(HazelcastServerCachingProvider.createCachingProvider(instance));
        return getCachingProvider();
    }
    
    /**
     * Getter accessor for attribute 'stormforgeConfig'.
     *
     * @return
     *       current value of 'stormforgeConfig'
     */
    public Config getStormForgeConfig() {
        return stormforgeConfig;
    }

    /**
     * Setter accessor for attribute 'stormforgeConfig'.
     * @param stormforgeConfig
     * 		new value for 'stormforgeConfig '
     */
    public void setStormForgeConfig(Config stormforgeConfig) {
        this.stormforgeConfig = stormforgeConfig;
    }

}
