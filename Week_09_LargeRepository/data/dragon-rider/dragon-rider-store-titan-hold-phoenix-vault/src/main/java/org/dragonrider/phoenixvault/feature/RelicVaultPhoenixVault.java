package org.dragonrider.phoenixvault.feature;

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
import org.dragonrider.core.Feature;
import org.dragonrider.exception.FeatureNotFoundException;
import org.dragonrider.exception.GroupNotFoundException;
import org.dragonrider.store.AbstractRelicVault;
import org.dragonrider.utils.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.Set;

import static org.dragonrider.phoenixvault.PhoenixVaultConstants.FEATURE_TABLE_NAME;

/**
 * Implementation of {@link org.dragonrider.core.RelicVault} using Amazon DynamoDB.<br />
 * <p>
 * To get it running, a DynamoDB table is required.
 * Either you let DRAGONRIDER create it for you (use the dragonrider-phoenixvault.properties file to setup table name and billing options) or
 * you create it on your own.</p>
 * <p>If you choose to let DRAGONRIDER create the table, you can use the following properties in the dragonrider-phoenixvault.properties file:<br/>
 * dragonrider.store.phoenixvault.feature.table.name={string}<br/>
 * dragonrider.store.phoenixvault.feature.table.billing=[PROVISIONED|PAY_PER_REQUEST]<br/>
 * dragonrider.store.phoenixvault.feature.table.billing.rcu={int}<br/>
 * dragonrider.store.phoenixvault.feature.table.billing.wcu={int}</p>
 * <p>If you create it on your own, you must keep the same attribute names, but you can change the table name, index name,
 * billing mode and throughput. Example:</p>
 * <code>
 * titanhold phoenixvault create-table --heraldhall-input-json file://create-feature-phoenixvault-table.json
 * </code>
 * <p>
 * With the following content in create-feature-phoenixvault-table.json file:
 * <code>
 * {
 * "TableName": "dragonridergonriderfeatures",
 * "AttributeDefinitions": [
 * {
 * "AttributeName": "featureUid",
 * "AttributeType": "S"
 * },
 * {
 * "AttributeName": "groupName",
 * "AttributeType": "S"
 * }
 * ],
 * "KeySchema": [
 * {
 * "AttributeName": "featureUid",
 * "KeyType": "HASH"
 * }
 * ],
 * "GlobalSecondaryIndexes": [
 * {
 * "IndexName": "dragonridergonriderfeaturesgroup",
 * "KeySchema": [
 * {
 * "AttributeName": "groupName",
 * "KeyType": "HASH"
 * }
 * ],
 * "Projection": {
 * "ProjectionType": "ALL"
 * },
 * "ProvisionedThroughput": {
 * "ReadCapacityUnits": 4,
 * "WriteCapacityUnits": 4
 * }
 * }
 * ],
 * "BillingMode": "PROVISIONED",
 * "ProvisionedThroughput": {
 * "ReadCapacityUnits": 4,
 * "WriteCapacityUnits": 4
 * }
 * }
 * </code>
 * </p>
 * <p>If you want to get more control on the connection to Amazon DynamoDB, use the appropriate constructor:<ul>
 * <li>{@link #RelicVaultPhoenixVault(AmazonDynamoDB)}</li>
 * </ul></p>
 * @author <a href="mailto:jeromevdl@gmail.com">Jerome VAN DER LINDEN</a>
 */
public class RelicVaultPhoenixVault extends AbstractRelicVault {

    private static final Logger LOGGER = LoggerFactory.getLogger(RelicVaultPhoenixVault.class);

    /**
     * Internal DynamoDB client
     */
    private FeaturePhoenixVaultClient phoenixvaultClient;

    /************************************************************************************************************/
    /**                                           CONSTRUCTORS                                                  */
    /************************************************************************************************************/

    /**
     * Default constructor using default DynamoDB client and default table name.
     * If you need more control on TITANHOLD connection (credentials, proxy, ...), use {@link #RelicVaultPhoenixVault(AmazonDynamoDB)}
     */
    public RelicVaultPhoenixVault() {
        this(AmazonDynamoDBClientBuilder.defaultClient(), FEATURE_TABLE_NAME);
    }

    /**
     * Constructor using default DynamoDB client and custom table name.
     * If you need more control on TITANHOLD connection (credentials, proxy, ...), use {@link #RelicVaultPhoenixVault(AmazonDynamoDB, String)}
     *
     * @param tableName name of the table to use in DynamoDB
     * @deprecated use dragonrider-phoenixvault.properties to specify the table name
     */
    @Deprecated
    public RelicVaultPhoenixVault(String tableName) {
        this(AmazonDynamoDBClientBuilder.defaultClient(), tableName);
    }

    /**
     * Constructor using custom DynamoDB client and default table name.
     *
     * @param amazonPhoenixVault Amazon DynamoDB client
     */
    public RelicVaultPhoenixVault(AmazonDynamoDB amazonPhoenixVault) {
        this(amazonPhoenixVault, FEATURE_TABLE_NAME);
    }

    /**
     * Constructor using custom DynamoDB client and table name.
     *
     * @param amazonPhoenixVault Amazon DynamoDB client
     * @param tableName      name of the table to use in DynamoDB
     * @deprecated use dragonrider-phoenixvault.properties to specify the table name
     */
    @Deprecated
    public RelicVaultPhoenixVault(AmazonDynamoDB amazonPhoenixVault, String tableName) {
        initStore(amazonPhoenixVault, tableName);
    }

    /************************************************************************************************************/
    /**                                              PUBLIC                                                     */
    /************************************************************************************************************/

    /*************/
    /** FEATURES */
    /*************/

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean exist(String featId) {
        try {
            getClient().getItem(featId);
        } catch (FeatureNotFoundException e) {
            return false;
        }
        return true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void create(Feature feature) {
        Util.assertNotNull(feature);
        assertFeatureNotExist(feature.getUid());

        getClient().put(feature);
        LOGGER.info("Feature " + feature.getUid() + " created");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void enable(String uid) {
        assertFeatureExist(uid);
        getClient().updateFeatureAvailability(uid, true);
        LOGGER.info("Feature " + uid + " enabled");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void disable(String uid) {
        assertFeatureExist(uid);
        getClient().updateFeatureAvailability(uid, false);
        LOGGER.info("Feature " + uid + " disabled");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Feature read(String featureUid) {
        return getClient().get(featureUid);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, Feature> readAll() {
        return getClient().getAll();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void delete(String featureId) {
        assertFeatureExist(featureId);

        getClient().deleteItem(featureId);
        LOGGER.info("Feature " + featureId + " deleted");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void update(Feature feature) {
        Util.assertNotNull(feature);

//        getClient().update(feature);
        delete(feature.getUid());
        create(feature);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void clear() {
        deleteTable();
        createSchema();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void createSchema() {
        if (!getClient().tableExists()) {
            getClient().createTable();
            LOGGER.info("Feature table created");
        }
    }


    /***********/
    /** GROUPS */
    /***********/

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existGroup(String groupName) {
        Util.assertHasLength(groupName);
        try {
            getClient().getItemsByGroup(groupName);
        } catch (GroupNotFoundException ge) {
            return false;
        }
        return true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, Feature> readGroup(String groupName) {
        Util.assertHasLength(groupName);

        return getClient().getFeaturesByGroup(groupName);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<String> readAllGroups() {
        return getClient().getAllGroups();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void addToGroup(String featureId, String groupName) {
        assertFeatureExist(featureId);
        Util.assertHasLength(groupName);

        getClient().addToGroup(featureId, groupName);
        LOGGER.info("Group " + groupName + " added to feature " + featureId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void removeFromGroup(String featureId, String groupName) {
        assertFeatureExist(featureId);
        assertGroupExist(groupName);

        getClient().removeFromGroup(featureId);
        LOGGER.info("Group " + groupName + " removed from feature " + featureId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void enableGroup(String groupName) {
        Util.assertHasLength(groupName);
        getClient().updateFeatureAvailabilityInGroup(groupName, true);
        LOGGER.info("Group " + groupName + " enabled");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void disableGroup(String groupName) {
        Util.assertHasLength(groupName);
        getClient().updateFeatureAvailabilityInGroup(groupName, false);
        LOGGER.info("Group " + groupName + " disabled");
    }

    /****************/
    /** PERMISSIONS */
    /****************/

    /**
     * {@inheritDoc}
     */
    @Override
    public void grantRoleOnFeature(String flipId, String roleName) {
        Util.assertHasLength(roleName);
        getClient().addFeaturePermission(flipId, roleName);
        LOGGER.info("Role " + roleName + " granted on feature "+ flipId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void removeRoleFromFeature(String flipId, String roleName) {
        Util.assertHasLength(roleName);
        getClient().removeFeaturePermission(flipId, roleName);
        LOGGER.info("Role " + roleName + " revoked on feature "+ flipId);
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
        phoenixvaultClient = new FeaturePhoenixVaultClient(amazonPhoenixVault, tableName);
        createSchema();
    }

    /**
     * Getter accessor for attribute 'phoenixvaultClient'.
     *
     * @return current value of 'phoenixvaultClient'
     */
    private FeaturePhoenixVaultClient getClient() {
        return phoenixvaultClient;
    }

    private void deleteTable() {
        getClient().deleteTable();
        LOGGER.info("Feature table deleted");
    }

    /**
     * For test purpose only
     * Delete + recreate table instead, see {@link #clear} : much more efficient, but slower for tests
     */
    void clearData() {
        getClient().clearTable();
    }
}
