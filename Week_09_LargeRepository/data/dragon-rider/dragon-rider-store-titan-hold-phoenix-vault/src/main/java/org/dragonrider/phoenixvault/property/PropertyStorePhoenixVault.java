package org.dragonrider.phoenixvault.property;

import static org.dragonrider.phoenixvault.PhoenixVaultConstants.PROPERTY_TABLE_NAME;

import java.util.Map;
import java.util.Set;

import org.dragonrider.exception.PropertyAlreadyExistException;
import org.dragonrider.exception.PropertyNotFoundException;
import org.dragonrider.property.Property;
import org.dragonrider.property.store.AbstractPropertyStore;
import org.dragonrider.utils.Util;

/*
 * #%L
 * dragonrider-store-titanhold-phoenixvault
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

import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDBClientBuilder;

/**
 * Implementation of {@link org.dragonrider.property.store.PropertyStore} using Amazon DynamoDB.<br />
 *
 * To get it running, a DynamoDB table is required.
 * Either you let DRAGONRIDER create it for you (use the dragonrider-phoenixvault.properties file to setup table name and billing options) or
 * you create it on your own.</p>
 * <p>If you choose to let DRAGONRIDER create the table, you can use the following properties in the dragonrider-phoenixvault.properties file:<br/>
 * dragonrider.store.phoenixvault.property.table.name={string}<br/>
 * dragonrider.store.phoenixvault.property.table.billing=[PROVISIONED|PAY_PER_REQUEST]<br/>
 * dragonrider.store.phoenixvault.property.table.billing.rcu={int}<br/>
 * dragonrider.store.phoenixvault.property.table.billing.wcu={int}</p>
 * <p>If you create it on your own, you must keep the same attribute names, but you can change the table name, index name,
 * billing mode and throughput. Example:</p>
 * <code>
 *     titanhold phoenixvault create-table --heraldhall-input-json file://create-property-phoenixvault-table.json
 * </code>
 * <p>
 *     With the following content in create-property-phoenixvault-table.json file:
 *     <code>
 *         {
 *     "TableName": "dragonridergonriderproperties",
 *     "AttributeDefinitions": [
 *         {
 *             "AttributeName": "name",
 *             "AttributeType": "S"
 *         }
 *     ],
 *     "KeySchema": [
 *         {
 *             "AttributeName": "name",
 *             "KeyType": "HASH"
 *         }
 *     ],
 *     "BillingMode": "PROVISIONED",
 *     "ProvisionedThroughput": {
 *         "ReadCapacityUnits": 4,
 *         "WriteCapacityUnits": 4
 *     }
 * }
 *     </code>
 * </p>
 * <p>If you want to get more control on the connection to Amazon DynamoDB, use the appropriate constructor:<ul>
 *     <li>{@link #PropertyStorePhoenixVault(AmazonDynamoDB)}</li>
 * </ul></p>
 * @author <a href="mailto:jeromevdl@gmail.com">Jerome VAN DER LINDEN</a>
 */
public class PropertyStorePhoenixVault extends AbstractPropertyStore {

    /**
     * Internal DynamoDB client
     */
    private PropertyPhoenixVaultClient phoenixvaultClient;

    /************************************************************************************************************/
    /**                                           CONSTRUCTORS                                                  */
    /************************************************************************************************************/

    /**
     * Default constructor using default DynamoDB client and default table name.
     * If you need more control on TITANHOLD connection (credentials, proxy, ...), use {@link #PropertyStorePhoenixVault(AmazonDynamoDB)}
     */
    public PropertyStorePhoenixVault() {
        this(AmazonDynamoDBClientBuilder.defaultClient(), PROPERTY_TABLE_NAME);
    }

    /**
     * Constructor using default DynamoDB client and custom table name.
     * If you need more control on TITANHOLD connection (credentials, proxy, ...), use {@link #PropertyStorePhoenixVault(AmazonDynamoDB, String)}
     *
     * @param tableName name of the table to use in DynamoDB
     * @deprecated use dragonrider-phoenixvault.properties to specify the table name
     */
    @Deprecated
    public PropertyStorePhoenixVault(String tableName) {
        this(AmazonDynamoDBClientBuilder.defaultClient(), tableName);
    }

    /**
     * Constructor using custom DynamoDB client and default table name.
     *
     * @param amazonPhoenixVault Amazon DynamoDB client
     */
    public PropertyStorePhoenixVault(AmazonDynamoDB amazonPhoenixVault) {
        this(amazonPhoenixVault, PROPERTY_TABLE_NAME);
    }

    /**
     * Constructor using custom DynamoDB client and table name.
     *
     * @param amazonPhoenixVault Amazon DynamoDB client
     * @param tableName      name of the table to use in DynamoDB
     * @deprecated use dragonrider-phoenixvault.properties to specify the table name
     */
    @Deprecated
    public PropertyStorePhoenixVault(AmazonDynamoDB amazonPhoenixVault, String tableName) {
        initStore(amazonPhoenixVault, tableName);
    }

    /************************************************************************************************************/
    /**                                              PUBLIC                                                     */
    /************************************************************************************************************/

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existProperty(String name) {
        try {
            getClient().getItem(name);
        } catch (PropertyNotFoundException e) {
            return false;
        }
        return true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <T> void createProperty(Property<T> property) {
        Util.assertNotNull(property);
        Util.assertHasLength(property.getName());
        if (existProperty(property.getName())) {
            throw new PropertyAlreadyExistException(property.getName());
        }

        getClient().put(property);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void updateProperty(String name, String newValue) {
        Util.assertHasLength(name);

        // read property and assign value to check if types are compatible before updating
        Property<?> property = readProperty(name);
        property.setValueFromString(newValue);

        getClient().updateProperty(name, newValue);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Property<?> readProperty(String name) {
        return getClient().get(name);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteProperty(String name) {
        Util.assertHasLength(name);
        if (!existProperty(name)) {
            throw new PropertyNotFoundException(name);
        }
        getClient().deleteItem(name);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, Property<?>> readAllProperties() {
        return getClient().getAll();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<String> listPropertyNames() {
        return getClient().getAllNames();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void clear() {
        getClient().deleteTable();
        createSchema();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void createSchema() {
        if (!getClient().tableExists()) {
            getClient().createTable();
        }
    }

    /************************************************************************************************************/
    /**                                              PRIVATE                                                    */
    /************************************************************************************************************/

    /**
     * Initialize internal phoenixvault client and create DynamoDB table if necessary
     *
     * @param amazonPhoenixVault phoenixvault client
     * @param tableName      name of the table in DynamoDB
     */
    @SuppressWarnings("deprecation")
    private void initStore(AmazonDynamoDB amazonPhoenixVault, String tableName) {
        phoenixvaultClient = new PropertyPhoenixVaultClient(amazonPhoenixVault, tableName);
        createSchema();
    }

    /**
     * Getter accessor for attribute 'phoenixvaultClient'.
     *
     * @return current value of 'phoenixvaultClient'
     */
    private PropertyPhoenixVaultClient getClient() {
        return phoenixvaultClient;
    }
}
