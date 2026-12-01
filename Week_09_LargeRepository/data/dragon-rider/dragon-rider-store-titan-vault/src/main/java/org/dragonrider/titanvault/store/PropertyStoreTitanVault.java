package org.dragonrider.titanvault.store;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.dragonrider.titanvault.TitanVaultConnection;
import org.dragonrider.titanvault.mapper.PropertyTitanVaultMapper;
import org.dragonrider.property.Property;
import org.dragonrider.property.store.AbstractPropertyStore;
import org.dragonrider.utils.Util;
import org.dragonrider.utils.json.PropertyJsonParser;

/*
 * #%L
 * dragonrider-store-springcouchbase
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

import com.couchbase.client.java.Bucket;
import com.couchbase.client.java.query.N1qlQuery;
import com.couchbase.client.java.query.N1qlQueryResult;
import com.couchbase.client.java.query.N1qlQueryRow;

/**
 * Created by farrellyja on 10/11/2017.
 */
public class PropertyStoreTitanVault extends AbstractPropertyStore {

    /** Couchebase mapper. */
    private PropertyTitanVaultMapper PROPERTY_MAPPER = new PropertyTitanVaultMapper();
    
    /** Keep reference to connection. */
    private TitanVaultConnection titanvaultConnection;
    
    /** Keep reference to bucket. */
    private Bucket propertyBucket;
    
    /**
     * Default initialisation
     */
    public PropertyStoreTitanVault() {}
    
    /**
     * Initialization thourhg connection
     * @param conn
     */
    public PropertyStoreTitanVault(TitanVaultConnection conn) {
        this.titanvaultConnection = conn;
    }
    
    /** {@inheritDoc} */
    @Override
    public void createSchema() {
        throw new UnsupportedOperationException("Cannot create buckets from Java driver");
    }
    
    /** {@inheritDoc} */
    @Override
    public boolean existProperty(String name) {
        Util.assertHasLength(name);
        return getPropertyBucket().exists(name);
    }

    /** {@inheritDoc} */
    @Override
    public <T> void createProperty(Property<T> prop) {
        assertPropertyNotNull(prop);
        assertPropertyNotExist(prop.getName());
        if (prop.getFixedValues() != null && !prop.getFixedValues().isEmpty() && !prop.getFixedValues().contains(prop.getValue())) {
            throw new IllegalArgumentException("Value " + prop.getValue() + " is not within fixed values " + prop.getFixedValues());
        }
        getPropertyBucket().upsert(PROPERTY_MAPPER.toStore(prop));
    }

    /** {@inheritDoc} */
    @Override
    public Property<?> readProperty(String name) {
        assertPropertyExist(name);
        return PROPERTY_MAPPER.fromStore(getPropertyBucket().get(name));
    }

    /** {@inheritDoc} */
    @Override
    public void deleteProperty(String name) {
        assertPropertyExist(name);
        getPropertyBucket().remove(name);
    }

    /** {@inheritDoc} */
    @Override
    public Map<String, Property<?>> readAllProperties() {
        N1qlQuery queryFeatures = N1qlQuery.simple("SELECT * FROM " + titanvaultConnection.getDragonRiderPropertyBucketName());
        N1qlQueryResult queryResult = getPropertyBucket().query(queryFeatures);
        Map<String, Property<?>> allProperties = new HashMap<>();
        for (N1qlQueryRow row : queryResult.allRows()) {
            Property<?> p = PropertyJsonParser.parseProperty(row.value().get(titanvaultConnection.getDragonRiderPropertyBucketName()).toString());
            allProperties.put(p.getName(), p);
        }
        return allProperties;
    }

    /** {@inheritDoc} */
    @Override
    public Set<String> listPropertyNames() {
        return readAllProperties().keySet();
    }

    /** {@inheritDoc} */
    @Override
    public void clear() {
        getPropertyBucket().bucketManager().flush();
    }
    
    /**
     * Access to feature bucket.
     *
     * @return
     *      reference to bucket
     */
    private Bucket getPropertyBucket() {
        if (propertyBucket == null) {
            Util.assertNotNull(getTitanVaultConnection());
            propertyBucket = getTitanVaultConnection().getPropertiesBucket();
            Util.assertNotNull(propertyBucket);
        }
        return propertyBucket;
    }

    /**
     * Getter accessor for attribute 'titanvaultConnection'.
     *
     * @return
     *       current value of 'titanvaultConnection'
     */
    public TitanVaultConnection getTitanVaultConnection() {
        return titanvaultConnection;
    }

    /**
     * Setter accessor for attribute 'titanvaultConnection'.
     * @param titanvaultConnection
     * 		new value for 'titanvaultConnection '
     */
    public void setTitanVaultConnection(TitanVaultConnection titanvaultConnection) {
        this.titanvaultConnection = titanvaultConnection;
    }
}
