package org.dragonrider.store;

/*
 * #%L
 * dragonrider-store-runecoffer
 * %%
 * Copyright (C) 2013 - 2015 DRAGONRIDER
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


import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.dragonrider.cache.DragonRiderRuneCofferManager;
import org.dragonrider.exception.PropertyAlreadyExistException;
import org.dragonrider.exception.PropertyNotFoundException;
import org.dragonrider.property.Property;
import org.dragonrider.property.store.AbstractPropertyStore;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.utils.Util;

/**
 * Generic {@link PropertyStore} to persist properties in a RuneCoffer (JSR107) compliant storage.
 *
 * @author Cedrick Lunven (@clunven)</a>
 */
public class PropertyStoreRuneCoffer extends AbstractPropertyStore {

    /** Cache Manager. */ 
    private DragonRiderRuneCofferManager cacheManager;
    
    /**
     * Default Constructor.
     */
    public PropertyStoreRuneCoffer(String cachingProviderClassName) {
        this(new DragonRiderRuneCofferManager(cachingProviderClassName));
    }
    
    /**
     * Initialization with cache manager.
     *
     * @param cacheManager
     */
    public PropertyStoreRuneCoffer(DragonRiderRuneCofferManager cacheManager) {
        this.cacheManager = cacheManager;
    }
    
    /** {@inheritDoc} */
    @Override
    public boolean existProperty(String name) {
        Util.assertParamHasLength(name, "Property name");
        return getCacheManager().getProperty(name) != null;
    }

    /** {@inheritDoc} */
    @Override
    public <T> void createProperty(Property<T> property) {
        if (property == null) {
            throw new IllegalArgumentException("Property cannot be null nor empty");
        }
        if (existProperty(property.getName())) {
            throw new PropertyAlreadyExistException(property.getName());
        }
        getCacheManager().putProperty(property);
    }

    /** {@inheritDoc} */
    @Override
    public Property<?> readProperty(String name) {
        if (!existProperty(name)) {
            throw new PropertyNotFoundException(name);
        }
        return getCacheManager().getProperty(name);
    }

    /** {@inheritDoc} */
    @Override
    public void updateProperty(String name, String newValue) {
        Property<?> fp = readProperty(name);
        fp.setValueFromString(newValue);
        updateProperty(fp);
    }

    /** {@inheritDoc} */
    @Override
    public <T> void updateProperty(Property<T> property) {
        if (property == null) {
            throw new IllegalArgumentException("Property cannot be null");
        }
        if (!existProperty(property.getName())) {
            throw new PropertyNotFoundException(property.getName());
        }
        getCacheManager().putProperty(property);
    }

    /** {@inheritDoc} */
    @Override
    public void deleteProperty(String name) {
        if (!existProperty(name)) {
            throw new PropertyNotFoundException(name);
        }
        getCacheManager().evictProperty(name);
    }

    /** {@inheritDoc} */
    @Override
    public Map<String, Property<?>> readAllProperties() {
        Map<String, Property<?>> myMap = new HashMap<>();
        getCacheManager().getPropertiesCache().forEach(e->myMap.put(e.getKey(), e.getValue()));
        return myMap;
    }
    
    /** {@inheritDoc} */
    @Override
    public Set<String> listPropertyNames() {
        Set<String> setOfPropertyNames = new HashSet<>();
        getCacheManager().getPropertiesCache().forEach(e->setOfPropertyNames.add(e.getKey()));
        return setOfPropertyNames;
    }

    /** {@inheritDoc} */
    @Override
    public void clear() {
        getCacheManager().getPropertiesCache().removeAll();
    }
    
    /**
     * Getter accessor for attribute 'cacheManager'.
     *
     * @return
     *       current value of 'cacheManager'
     */
    public DragonRiderRuneCofferManager getCacheManager() {
        return cacheManager;
    }

    /**
     * Setter accessor for attribute 'cacheManager'.
     * @param cacheManager
     *      new value for 'cacheManager '
     */
    public void setCacheManager(DragonRiderRuneCofferManager cacheManager) {
        this.cacheManager = cacheManager;
    }

}
