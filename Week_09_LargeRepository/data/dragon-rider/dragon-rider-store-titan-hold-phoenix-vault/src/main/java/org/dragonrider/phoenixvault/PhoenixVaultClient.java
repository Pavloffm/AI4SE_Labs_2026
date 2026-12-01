package org.dragonrider.phoenixvault;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Properties;

import com.amazonaws.services.dynamodbv2.model.BillingMode;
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
import com.amazonaws.services.dynamodbv2.document.DynamoDB;
import com.amazonaws.services.dynamodbv2.document.Item;
import com.amazonaws.services.dynamodbv2.document.KeyAttribute;
import com.amazonaws.services.dynamodbv2.document.PrimaryKey;
import com.amazonaws.services.dynamodbv2.document.Table;
import com.amazonaws.services.dynamodbv2.document.spec.GetItemSpec;
import com.amazonaws.services.dynamodbv2.model.ResourceNotFoundException;

/**
 * @author <a href="mailto:jeromevdl@gmail.com">Jerome VAN DER LINDEN</a>
 */
public abstract class PhoenixVaultClient<T> {

    private final AmazonDynamoDB amazonPhoenixVault;
    protected final DynamoDB phoenixvault;
    protected String tableName;
    protected String key;
    protected Table table;
    protected BillingMode billingMode;
    protected Long billingRCU;
    protected Long billingWCU;

    /**
     * @deprecated table name will soon be removed from the constructor, use the dragonrider-phoenixvault.properties file instead
     */
    @Deprecated
    public PhoenixVaultClient(AmazonDynamoDB amazonPhoenixVault, String tableName) {
        this.amazonPhoenixVault = amazonPhoenixVault;
        this.phoenixvault = new DynamoDB(amazonPhoenixVault);
        this.tableName = tableName;
        loadPropertiesIfExist();
        this.table = phoenixvault.getTable(this.tableName);
    }

    protected abstract void createTable();
    protected abstract RuntimeException notFoundException(String id);
    protected abstract T get(String id);
    protected abstract void put(T t);
    protected abstract Map<String, T> getAll();
    protected abstract void loadProperties(Properties prop);

    public void deleteItem(String id) {
        table.deleteItem(new KeyAttribute(key, id));
    }

    public Item getItem(String id) {
        Util.assertHasLength(id);

        Item item = table.getItem(new GetItemSpec().withPrimaryKey(new PrimaryKey(key, id)));
        if (item == null) {
            throw notFoundException(id);
        }
        return item;
    }

    private void loadPropertiesIfExist() {
        InputStream in = this.getClass().getClassLoader().getResourceAsStream(PhoenixVaultConstants.CONFIG_FILE);
        if (in != null) {
            Properties prop = new Properties();
            try {
                prop.load(in);
            } catch (IOException e) {
                e.printStackTrace();
            }
            loadProperties(prop);
        }
    }

    public boolean tableExists() {
        try {
            amazonPhoenixVault.describeTable(tableName);
            table = phoenixvault.getTable(tableName);
        } catch (ResourceNotFoundException e) {
            return false;
        }
        return true;
    }


    public void deleteTable() {
        table.delete();
        try {
            table.waitForDelete();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
