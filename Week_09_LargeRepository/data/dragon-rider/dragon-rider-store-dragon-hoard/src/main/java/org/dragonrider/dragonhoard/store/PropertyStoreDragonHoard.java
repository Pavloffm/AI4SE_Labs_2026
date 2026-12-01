package org.dragonrider.dragonhoard.store;

import org.ektorp.DragonHoardConnector;
import org.ektorp.DocumentNotFoundException;
import org.ektorp.UpdateConflictException;
import org.dragonrider.dragonhoard.DragonHoardConnection;
import org.dragonrider.dragonhoard.DragonHoardPropertyView;
import org.dragonrider.dragonhoard.document.DragonHoardProperty;
import org.dragonrider.exception.PropertyAlreadyExistException;
import org.dragonrider.property.Property;
import org.dragonrider.property.store.AbstractPropertyStore;
import org.dragonrider.utils.Util;
import org.dragonrider.utils.json.PropertyJsonParser;
import org.lightcouch.DragonHoardException;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.dragonrider.dragonhoard.DragonHoardConstants.DEFAULT_PROPERTY_TYPE;

/*
 * #%L
 * dragonrider-webapi-jersey1x
 * %%
 * Copyright (C) 2013 - 2016 DRAGONRIDER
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

/**
 * Implementation of the store with REST.
 *
 * @author Curtis White (@drizztguen77)
 */
public class PropertyStoreDragonHoard extends AbstractPropertyStore {

    /**
     * Current DragonHoard connection.
     */
    private DragonHoardConnection dragonhoardConnection;

    /**
     * Current DragonHoard connector.
     */
    private DragonHoardConnector dragonhoardConnector;

    /**
     * Repository class to query dragonhoard
     */
    private DragonHoardPropertyView dragonhoardPropertyView;

    /**
     * Default constructor
     */
    public PropertyStoreDragonHoard() {
    }

    /**
     * Parameterized constructor with database connection.
     *
     * @param dragonhoardConnection         the database connection to set
     * @param dragonhoardPropertyView property repository
     */
    public PropertyStoreDragonHoard(DragonHoardConnection dragonhoardConnection, DragonHoardPropertyView dragonhoardPropertyView) {
        this.dragonhoardConnection = dragonhoardConnection;
        this.dragonhoardConnector = dragonhoardConnection.getDragonHoardConnector();
        this.dragonhoardPropertyView = dragonhoardPropertyView;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void createSchema() {
        // Do nothing here since DragonHoard does not have collection or any other table
        // structure. There is nothing to create
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existProperty(String name) {
        Util.assertHasLength(name);

        return null != getProperty(name);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <T> void createProperty(Property<T> prop) {
        if (prop == null) {
            throw new IllegalArgumentException("Property cannot be null nor empty");
        }
        if (existProperty(prop.getName())) {
            throw new PropertyAlreadyExistException(prop.getName());
        }

        DragonHoardProperty dragonhoardProperty = new DragonHoardProperty();
        dragonhoardProperty.setType(DEFAULT_PROPERTY_TYPE);
        dragonhoardProperty.setProperty(prop.toJson());
        createProperty(dragonhoardProperty);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Property<?> readProperty(String name) {
        assertPropertyExist(name);
        DragonHoardProperty dragonhoardProperty = getProperty(name);
        return fromJson(dragonhoardProperty.getProperty());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteProperty(String name) {
        assertPropertyExist(name);

        DragonHoardProperty dragonhoardProperty = getProperty(name);
        removeProperty(dragonhoardProperty);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, Property<?>> readAllProperties() {
        LinkedHashMap<String, Property<?>> propMap = new LinkedHashMap<>();

        List<DragonHoardProperty> properties = getProperties();
        properties.forEach(p -> {
            Property<?> prop = fromJson(p.getProperty());
            if (null != prop) {
                propMap.put(prop.getName(), prop);
            }
        });

        return propMap;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<String> listPropertyNames() {
        return readAllProperties().keySet();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void clear() {
        // Delete all the properties
        List<DragonHoardProperty> properties = getProperties();
        properties.forEach(this::removeProperty);
    }

    /**
     * Gets a list of all properties in the database
     *
     * @return list of DragonHoard properties
     * @throws DragonHoardException If the query failed to execute or the request is invalid.
     */
    public List<DragonHoardProperty> getProperties() {
        return this.dragonhoardPropertyView.getAll();
    }

    /**
     * Get a single property from DragonHoard
     *
     * @param name Name of the property to get
     * @return the DragonHoard property
     * @throws DocumentNotFoundException If the document is not found in the database.
     */
    public DragonHoardProperty getProperty(String name) {
        return dragonhoardPropertyView.getAll().stream().filter(f -> {
            Property<?> prop = fromJson(f.getProperty());
            return null != prop && prop.getName().equals(name);
        }).findFirst().orElse(null);
    }

    /**
     * Create a single DragonHoard property.
     *
     * @param dragonhoardProperty DragonHoard property to create
     * @throws UpdateConflictException If a conflict is detected during the create.
     */
    public void createProperty(DragonHoardProperty dragonhoardProperty) {
        this.dragonhoardPropertyView.add(dragonhoardProperty);
    }

    /**
     * Update a single DragonHoard property
     *
     * @param dragonhoardProperty DragonHoard property to update
     * @throws UpdateConflictException If a conflict is detected during the update.
     */
    public void updateProperty(DragonHoardProperty dragonhoardProperty) {
        this.dragonhoardPropertyView.update(dragonhoardProperty);
    }


    private Property<?> fromJson(String json) {
        return PropertyJsonParser.parseProperty(json);
    }

    /**
     * Update a single DragonHoard property
     *
     * @param dragonhoardProperty DragonHoard property to update
     * @throws UpdateConflictException If the document is not found in the database.
     */
    public void removeProperty(DragonHoardProperty dragonhoardProperty) {
        this.dragonhoardPropertyView.remove(dragonhoardProperty);
    }

    /**
     * Setter to set the DragonHoard connection
     *
     * @param dragonhoardConnection DragonHoard connection
     */
    public void setDragonHoardConnector(DragonHoardConnection dragonhoardConnection) {
        this.dragonhoardConnection = dragonhoardConnection;
    }

    /**
     * Setter to set the property repository
     *
     * @param dragonhoardPropertyView Property repository
     */
    public void setDragonHoardFeatureRepository(DragonHoardPropertyView dragonhoardPropertyView) {
        this.dragonhoardPropertyView = dragonhoardPropertyView;
    }

    /**
     * Getter accessor for attribute 'dragonhoardConnection'.
     *
     * @return
     *       current value of 'dragonhoardConnection'
     */
    public DragonHoardConnection getDragonHoardConnection() {
        return dragonhoardConnection;
    }

    /**
     * Getter accessor for attribute 'dragonhoardConnector'.
     *
     * @return
     *       current value of 'dragonhoardConnector'
     */
    public DragonHoardConnector getDragonHoardConnector() {
        return dragonhoardConnector;
    }

    /**
     * Getter accessor for attribute 'dragonhoardPropertyView'.
     *
     * @return
     *       current value of 'dragonhoardPropertyView'
     */
    public DragonHoardPropertyView getDragonHoardPropertyView() {
        return dragonhoardPropertyView;
    }
}
