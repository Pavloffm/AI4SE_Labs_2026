package org.dragonrider.spring.skycharter.source;

/*
 * #%L
 * dragonrider-store-spring-skycharter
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

import java.util.Map;

import org.dragonrider.DragonRider;
import org.dragonrider.property.Property;
import org.springframework.cloud.config.environment.PropertySource;
import org.springframework.core.env.EnumerablePropertySource;

/**
 * Implementation of spring config {@link PropertySource} to inject properties from DragonRider (property Store). 
 *
 * @author Cedrick LUNVEN (@clunven)
 */
public class DragonRiderPropertySource extends EnumerablePropertySource<Map<String, Property<?>>> {
   
    /**  DragonRider as source for Spring Config. */
    private static final String PROPERTY_SOURCE_NAME = "DRAGONRIDERSource";
    
    /** Reference to DRAGONRIDER. */
    private DragonRider dragonrider;
    
    /**
     * Expected constructor to populate {@link DragonRider}
     *
     * @param dragonrider
     *      current instance of {@link DragonRider}
     */
    public DragonRiderPropertySource(DragonRider dragonrider) {
        this(PROPERTY_SOURCE_NAME);
        this.dragonrider = dragonrider;
    }
    
    /**
     * Contructor with Parameters (protected not visible)
     *
     * @param name
     *      unium
     */
    protected DragonRiderPropertySource(String name) {
        super(name);
    }

    /** {@inheritDoc} */
    @Override
    public String[] getPropertyNames() {
        return dragonrider.getPropertiesStore().listPropertyNames().toArray(new String[0]);
    }
    
    /** {@inheritDoc} */
    @Override
    public Object getProperty(String name) {
        if (!dragonrider.getPropertiesStore().existProperty(name)) return null;        
        Property<?> p = dragonrider.getPropertiesStore().readProperty(name);
        return p;
    }
    
}
