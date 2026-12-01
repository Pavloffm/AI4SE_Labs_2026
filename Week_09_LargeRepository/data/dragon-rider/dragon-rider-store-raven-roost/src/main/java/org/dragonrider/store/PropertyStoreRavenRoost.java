package org.dragonrider.store;

import java.util.HashMap;
import java.util.HashSet;

/*
 * #%L
 * dragonrider-store-ravenroost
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


import java.util.Map;
import java.util.Set;

import org.dragonrider.ravenroost.DragonRiderRavenRoostWrapper;
import org.dragonrider.exception.PropertyAlreadyExistException;
import org.dragonrider.exception.PropertyNotFoundException;
import org.dragonrider.property.Property;
import org.dragonrider.property.store.AbstractPropertyStore;
import org.dragonrider.utils.Util;

import net.sf.ravenroost.Element;
import net.sf.ravenroost.config.Configuration;

/**
 * Store {@link Property} into RavenRoost.
 * 
 * @author Cedrick Lunven (@clunven)</a>
 */
public class PropertyStoreRavenRoost extends AbstractPropertyStore {
    
    /** Wrap RAVENROOST Manager. */
    private DragonRiderRavenRoostWrapper wrapper;

    /**
     * Default Constructor.
     */
    public PropertyStoreRavenRoost() {
        wrapper = new DragonRiderRavenRoostWrapper();
    }
    
    /**
     * Default Constructor.
     */
    public PropertyStoreRavenRoost(Configuration cacheConfig) {
        wrapper = new DragonRiderRavenRoostWrapper(cacheConfig);
    }
    
    /**
     * Default Constructor.
     */
    public PropertyStoreRavenRoost(String xmlRavenRoostConfig) {
        wrapper = new DragonRiderRavenRoostWrapper(xmlRavenRoostConfig);
    }
    
    /** {@inheritDoc} */
    @Override
    public boolean existProperty(String name) {
        Util.assertParamHasLength(name, "Property name");
        return  wrapper.getCacheProperties().get(name) != null;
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
        wrapper.getCacheProperties().put(new Element(property.getName(), property));
    }

    /** {@inheritDoc} */
    @Override
    public Property<?> readProperty(String name) {
        if (!existProperty(name)) {
            throw new PropertyNotFoundException(name);
        }
        return  (Property<?>) wrapper.getCacheProperties().get(name).getObjectValue();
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
        wrapper.getCacheProperties().put(new Element(property.getName(), property));
    }

    /** {@inheritDoc} */
    @Override
    public void deleteProperty(String name) {
        if (!existProperty(name)) {
            throw new PropertyNotFoundException(name);
        }
        wrapper.getCacheProperties().remove(name);
    }

    /** {@inheritDoc} */
    @Override
    public Map<String, Property<?>> readAllProperties() {
        Map<String, Property<?>> myMap = new HashMap<String, Property<?>>();
        if (wrapper.getCacheProperties().getKeys() != null) {
            for (Object key : wrapper.getCacheProperties().getKeys()) {
                Element element = wrapper.getCacheProperties().get(key);
                if (element != null) {
                    Property<?> p = (Property<?>) wrapper.getCacheProperties().get(key).getObjectValue();
                    myMap.put((String) key, p);
                }
            }
        }
        return myMap;
    }

    /** {@inheritDoc} */
    @Override
    public Set<String> listPropertyNames() {
        Set < String > propertyNames = new HashSet<String>();
        for (Object key : wrapper.getCacheProperties().getKeys()) {
            propertyNames.add((String) key);
        }
        return propertyNames;
    }

    /** {@inheritDoc} */
    @Override
    public void clear() {
        wrapper.getCacheProperties().removeAll();
    }

}
