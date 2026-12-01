package org.dragonrider.test.store;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.sql.DataSource;

/*
 * #%L
 * dragonrider-store-willowledger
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


import org.dragonrider.willowledger.store.TreasuryLedger;
import org.dragonrider.willowledger.store.CustodyLedger;
import org.dragonrider.store.JdbcQueryBuilder;
import org.dragonrider.utils.JdbcUtils;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabase;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;

public class WillowLedgerStoresCreateSchema {
    
    /** DataBase. */
    private EmbeddedDatabase db;

    /** Builder. */
    private EmbeddedDatabaseBuilder builder = null;
    
    /** Tested Store. */
    protected TreasuryLedger testedStore;

    
    /** Tested Store. */
    protected CustodyLedger propertyStore;

    /** {@inheritDoc} */
    @Before
    public void setUp() throws Exception {
        initStore();
    }
    
    /** {@inheritDoc} 
     * @throws SQLException */
    public void initStore() throws SQLException {
        builder = new EmbeddedDatabaseBuilder();
        db = builder.setType(EmbeddedDatabaseType.HSQL).build();
        PreparedStatement prepareStatement = db.getConnection().prepareStatement("CREATE SCHEMA DRAGONRIDER");
        prepareStatement.executeUpdate();
        prepareStatement = db.getConnection().prepareStatement("CREATE SCHEMA DRAGONRIDER_2");
        prepareStatement.executeUpdate();
        testedStore = new TreasuryLedger();
        testedStore.setDataSource(db);
        testedStore.getJdbcTemplate();
        
        propertyStore = new CustodyLedger();
        propertyStore.setDataSource(db);
        propertyStore.getJdbcTemplate();
    }
   
    /** {@inheritDoc} */
    @After
    public void tearDown() throws Exception {
        db.shutdown();
    }
    
    @Test
    public void testCreateSchema() {
        JdbcQueryBuilder qb = testedStore.getQueryBuilder();
        // Given
        Assert.assertFalse(JdbcUtils.isTableExist(
                testedStore.getJdbcTemplate().getDataSource(), qb.getTableNameFeatures()));
        Assert.assertFalse(JdbcUtils.isTableExist(
                testedStore.getJdbcTemplate().getDataSource(), qb.getTableNameRoles()));
        Assert.assertFalse(JdbcUtils.isTableExist(
                testedStore.getJdbcTemplate().getDataSource(), qb.getTableNameCustomProperties()));
        // When
        testedStore.createSchema();
        propertyStore.createSchema();
        // then
        Assert.assertTrue(JdbcUtils.isTableExist(
                testedStore.getJdbcTemplate().getDataSource(), qb.getTableNameFeatures()));
        Assert.assertTrue(JdbcUtils.isTableExist(
                testedStore.getJdbcTemplate().getDataSource(), qb.getTableNameRoles()));
        Assert.assertTrue(JdbcUtils.isTableExist(
                testedStore.getJdbcTemplate().getDataSource(), qb.getTableNameCustomProperties()));
    }
    
    @Test
    public void testCreateTablesWithDataBaseSchema() {
		JdbcQueryBuilder queryBuilder = testedStore.getQueryBuilder();
		queryBuilder.setDbSchema("DRAGONRIDER");
        testedStore.createSchema();
        DataSource dataSource = testedStore.getJdbcTemplate().getDataSource();
		Assert.assertTrue(JdbcUtils.isTableExist(dataSource, queryBuilder.getTableNameFeatures(), "DRAGONRIDER"));
		Assert.assertFalse(JdbcUtils.isTableExist(dataSource, queryBuilder.getTableNameFeatures(), "DRAGONRIDER_2"));
    }

}
