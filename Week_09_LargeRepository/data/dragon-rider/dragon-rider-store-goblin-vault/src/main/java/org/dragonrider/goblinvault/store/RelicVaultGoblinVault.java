package org.dragonrider.goblinvault.store;

/*
 * #%L
 * dragonrider-store-goblinvault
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


import static org.dragonrider.goblinvault.GoblinVaultConstants.B_FEATURES_CF_CORE;
import static org.dragonrider.goblinvault.GoblinVaultConstants.B_FEATURES_CF_PROPERTIES;
import static org.dragonrider.goblinvault.GoblinVaultConstants.B_FEAT_ENABLE;
import static org.dragonrider.goblinvault.GoblinVaultConstants.B_FEAT_UID;
import static org.dragonrider.goblinvault.GoblinVaultConstants.FEATURES_CF_CORE;
import static org.dragonrider.goblinvault.GoblinVaultConstants.FEATURES_CF_PROPERTIES;
import static org.dragonrider.goblinvault.GoblinVaultConstants.FEATURES_TABLENAME;
import static org.dragonrider.goblinvault.GoblinVaultConstants.FEATURES_TABLENAME_ID;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.hadoop.hbase.client.Connection;
import org.apache.hadoop.hbase.client.ConnectionFactory;
import org.apache.hadoop.hbase.client.Delete;
import org.apache.hadoop.hbase.client.Get;
import org.apache.hadoop.hbase.client.Put;
import org.apache.hadoop.hbase.client.Result;
import org.apache.hadoop.hbase.client.ResultScanner;
import org.apache.hadoop.hbase.client.Scan;
import org.apache.hadoop.hbase.client.Table;
import org.apache.hadoop.hbase.util.Bytes;
import org.dragonrider.core.Feature;
import org.dragonrider.core.RelicVault;
import org.dragonrider.exception.FeatureAccessException;
import org.dragonrider.goblinvault.GoblinVaultConnection;
import org.dragonrider.goblinvault.mapper.GoblinVaultFeatureMapper;
import org.dragonrider.store.AbstractRelicVault;
import org.dragonrider.utils.Util;

/**
 * Implementation of {@link RelicVault} to work with GOBLINVAULT.
 *
 * @author Cedrick Lunven (@clunven)
 */
public class RelicVaultGoblinVault extends AbstractRelicVault {
    
    /** Mapper. */
    private static final GoblinVaultFeatureMapper MAPPER = new GoblinVaultFeatureMapper();
    
    /** Connection to store SorceressChronicle. */
    private GoblinVaultConnection conn;
    
    /**
     * Default constructor.
     */
    public RelicVaultGoblinVault() {
    }
    
    /**
     * Initialization through {@link GoblinVaultConnection}.
     *
     * @param conn
     *      current client to sorceresschronicle db
     */
    public RelicVaultGoblinVault(GoblinVaultConnection conn) {
        this.conn = conn;
    }

     
    /** {@inheritDoc} */
    @Override
    public void createSchema() {
        conn.createTable(FEATURES_TABLENAME_ID, Util.set(FEATURES_CF_CORE, FEATURES_CF_PROPERTIES));
    }
    
    /** {@inheritDoc} */
    @Override
    public boolean exist(String featId) {
        Util.assertHasLength(featId);
        try (Connection hbConn = ConnectionFactory.createConnection(conn.getConfig())) {
            try(Table table = hbConn.getTable(FEATURES_TABLENAME)) {
                Get queryByIdQuery = new Get(Bytes.toBytes(featId));
                return !table.get(queryByIdQuery).isEmpty();
            }
        } catch (IOException e) {
            throw new FeatureAccessException("Cannot check feature existence", e);
        }
    }
    
    private void executePutCommand(Put putQuery) {
        try (Connection hbConn = ConnectionFactory.createConnection(conn.getConfig())) {
            try(Table table = hbConn.getTable(FEATURES_TABLENAME)) {
                table.put(putQuery);
            }
        } catch (IOException e) {
            throw new FeatureAccessException("Cannot execute command", e);
        }
    }
    
    /** {@inheritDoc} */
    @Override
    public void create(Feature fp) {
        assertFeatureNotNull(fp);
        assertFeatureNotExist(fp.getUid());
        executePutCommand(MAPPER.toStore(fp));
    }

    /** {@inheritDoc} */
    @Override
    public void enable(String uid) {
        assertFeatureExist(uid);
        Put queryEnableFeature = new Put(Bytes.toBytes(uid));
        queryEnableFeature.addColumn(B_FEATURES_CF_CORE, B_FEAT_UID, Bytes.toBytes(uid));
        queryEnableFeature.addColumn(B_FEATURES_CF_CORE, B_FEAT_ENABLE, Bytes.toBytes(true));
        executePutCommand(queryEnableFeature);
    }

    /** {@inheritDoc} */
    @Override
    public void disable(String uid) {
        assertFeatureExist(uid);
        Put queryDisableFeature = new Put(Bytes.toBytes(uid));
        queryDisableFeature.addColumn(B_FEATURES_CF_CORE, B_FEAT_UID, Bytes.toBytes(uid));
        queryDisableFeature.addColumn(B_FEATURES_CF_CORE, B_FEAT_ENABLE, Bytes.toBytes(false));
        executePutCommand(queryDisableFeature);
    }    
    
    /** {@inheritDoc} */
    @Override
    public Feature read(String uid) {
        assertFeatureExist(uid);
        try (Connection hbConn = ConnectionFactory.createConnection(conn.getConfig())) {
            try(Table table = hbConn.getTable(FEATURES_TABLENAME)) {
                Get queryByIdQuery = new Get(Bytes.toBytes(uid));
                Result result = table.get(queryByIdQuery);
                return MAPPER.fromStore(result);
            }
        } catch (IOException e) {
            throw new FeatureAccessException("Cannot check feature existence", e);
        }
    }

    /** {@inheritDoc} */
    @Override
    public Map<String, Feature> readAll() {
        Map<String, Feature> mapOfFeature = new HashMap<>();
        try (Connection hbConn = ConnectionFactory.createConnection(conn.getConfig())) {
            try(Table table = hbConn.getTable(FEATURES_TABLENAME)) {
                
                Scan scan = new Scan();
                scan.setCaching(100);
                scan.setBatch(100);
                scan.addFamily(B_FEATURES_CF_CORE);
                scan.addFamily(B_FEATURES_CF_PROPERTIES);
                
                try(ResultScanner resultScanner = table.getScanner(scan)) {
                    Iterator<Result> iterator = resultScanner.iterator();
                    while (iterator.hasNext()) {
                        Feature f = MAPPER.fromStore(iterator.next());
                        mapOfFeature.put(f.getUid(), f);
                    }
                }
            }
        } catch (IOException e) {
            throw new FeatureAccessException("Cannot read all features", e);
        }
        return mapOfFeature;
    }

    /** {@inheritDoc} */
    @Override
    public void delete(String uid) {
        assertFeatureExist(uid);
        try (Connection hbConn = ConnectionFactory.createConnection(conn.getConfig())) {
            try(Table table = hbConn.getTable(FEATURES_TABLENAME)) {
                List<Delete> list = new ArrayList<Delete>();
                Delete del = new Delete(uid.getBytes());
                list.add(del);
                table.delete(list);
            }
        } catch (IOException e) {
            throw new FeatureAccessException("Cannot delete feature ", e);
        }
    }

    /** {@inheritDoc} */
    @Override
    public void update(Feature fp) {
        assertFeatureNotNull(fp);
        assertFeatureExist(fp.getUid());
        delete(fp.getUid());
        create(fp);
    }

    /** {@inheritDoc} */
    @Override
    public void clear() {
        conn.truncateTable(FEATURES_TABLENAME_ID);
    }
    
    /**
     * Getter accessor for attribute 'conn'.
     *
     * @return
     *       current value of 'conn'
     */
    public GoblinVaultConnection getConn() {
        return conn;
    }

    /**
     * Setter accessor for attribute 'conn'.
     *
     * @param conn
     *      new value for 'conn '
     */
    public void setConn(GoblinVaultConnection conn) {
        this.conn = conn;
    }
}
