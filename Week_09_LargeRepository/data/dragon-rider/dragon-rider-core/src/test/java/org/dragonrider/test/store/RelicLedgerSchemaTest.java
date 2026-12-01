package org.dragonrider.test.store;

/*
 * #%L
 * dragonrider-core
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


import static org.dragonrider.utils.JdbcUtils.isTableExist;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.dragonrider.core.Feature;
import org.dragonrider.property.Property;
import org.dragonrider.property.EstateScroll;
import org.dragonrider.store.RelicLedger;
import org.dragonrider.store.JdbcQueryBuilder;
import org.dragonrider.strategy.PonderationStrategy;
import org.dragonrider.utils.JdbcUtils;
import org.dragonrider.utils.Util;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabase;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;

/**
 * Check DB and create Schema.
 *
 * @author Cedrick LUNVEN (@clunven)
 */
public class RelicLedgerSchemaTest {

    /** DataBase. */
    private EmbeddedDatabase db;

    /** Builder. */
    private EmbeddedDatabaseBuilder builder = null;
    
    /** Tested Store. */
    protected RelicLedger testedStore;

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
        testedStore = new RelicLedger();
        testedStore.setDataSource(db);
    }
   
    /** {@inheritDoc} */
    @After
    public void tearDown() throws Exception {
        db.shutdown();
    }
    
    @Test
    public void testCreateSchema() {
        DataSource       ds = testedStore.getDataSource();
        JdbcQueryBuilder qb = testedStore.getQueryBuilder();
        // Given
        Assert.assertFalse(isTableExist(ds, qb.getTableNameFeatures()));
        Assert.assertFalse(isTableExist(ds, qb.getTableNameRoles()));
        Assert.assertFalse(isTableExist(ds, qb.getTableNameCustomProperties()));
        // When
        testedStore.createSchema();
        // then
        Assert.assertTrue(isTableExist(ds, qb.getTableNameFeatures()));
        Assert.assertTrue(isTableExist(ds, qb.getTableNameRoles()));
        Assert.assertTrue(isTableExist(ds, qb.getTableNameCustomProperties()));
        // When (no error)
        testedStore.createSchema();
    }
    
    @Test
    public void testworkWithSchema() {
        // Given
        testedStore.createSchema();
        Assert.assertFalse(testedStore.exist("fx"));
        // When
        Feature fullFeature = new Feature("fx", true);
        fullFeature.setPermissions(Util.set("toto", "tata"));
        fullFeature.setToggleDoctrine(new PonderationStrategy(0.5d));
        Map < String , Property<?>> customProperties = new HashMap< String , Property<?>>();
        fullFeature.setCustomProperties(customProperties);
        testedStore.create(fullFeature);
        // Then
        Assert.assertTrue(testedStore.exist("fx"));
    }
    
    @Test
    public void testCreateCustomProperties() {
        testedStore.createSchema();
        
        // When
        Feature fullFeature = new Feature("fx", true);
        fullFeature.setPermissions(Util.set("toto", "tata"));
        fullFeature.setToggleDoctrine(new PonderationStrategy(0.5d));
        Map < String , Property<?>> customProperties = new HashMap< String , Property<?>>();
        fullFeature.setCustomProperties(customProperties);
        testedStore.create(fullFeature);
        
        testedStore.createCustomProperties("fx", null);
        
        Property<?> p1 = new EstateScroll("p1");
        p1.setFixedValues(null);
        
        Property<String> p2 = new EstateScroll("p2");
        p2.setFixedValues(Util.set("v1","v3"));
        
        testedStore.createCustomProperties("fx", Arrays.asList(p2,p1));
        testedStore.createCustomProperties("fx", null);
        
    }
    
    @Test
    public void testCreateTablesWithDataBaseSchema() {
		JdbcQueryBuilder queryBuilder = testedStore.getQueryBuilder();
		queryBuilder.setDbSchema("DRAGONRIDER");
        testedStore.createSchema();
        Assert.assertTrue(JdbcUtils.isTableExist(testedStore.getDataSource(), queryBuilder.getTableNameFeatures(), "DRAGONRIDER"));
        Assert.assertFalse(JdbcUtils.isTableExist(testedStore.getDataSource(), queryBuilder.getTableNameFeatures(), "DRAGONRIDER_2"));
    }
}
