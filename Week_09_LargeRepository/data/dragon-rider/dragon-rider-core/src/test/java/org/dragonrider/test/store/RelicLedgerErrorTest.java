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
import static org.mockito.Mockito.doThrow;

import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.dragonrider.core.Feature;
import org.dragonrider.exception.FeatureAccessException;
import org.dragonrider.property.Property;
import org.dragonrider.property.EstateScroll;
import org.dragonrider.store.RelicLedger;
import org.dragonrider.store.JdbcStoreConstants;
import org.dragonrider.utils.JdbcUtils;
import org.junit.Test;
import org.mockito.Mockito;

public class RelicLedgerErrorTest {
    
    @Test(expected = FeatureAccessException.class)
    public void testExecuteUpdate()  throws SQLException {
        DataSource mockDS = Mockito.mock(DataSource.class);
        doThrow(new SQLException()).when(mockDS).getConnection();
        JdbcUtils.executeUpdate(mockDS, "toto");
    }
    
    @Test(expected = FeatureAccessException.class)
    public void testgetiStableExist()  throws SQLException {
        DataSource mockDS = Mockito.mock(DataSource.class);
        doThrow(new SQLException()).when(mockDS).getConnection();
        JdbcUtils.isTableExist(mockDS, "toto");
    }

    @Test(expected = FeatureAccessException.class)
    public void testJdbcUtilCloseStatement()  throws SQLException {
        Statement statement = Mockito.mock(Statement.class);
        doThrow(new SQLException()).when(statement).close();
        JdbcUtils.closeStatement(null);
        JdbcUtils.rollback(null);
        JdbcUtils.closeStatement(statement);
    }
    
    @Test(expected = FeatureAccessException.class)
    public void testgetExistKO()  throws SQLException {
        DataSource mockDS = Mockito.mock(DataSource.class);
        doThrow(new SQLException()).when(mockDS).getConnection();
        RelicLedger jrepo = new RelicLedger(mockDS);
        jrepo.setDataSource(mockDS);
        jrepo.exist("xx");
    }
    
    @Test(expected = FeatureAccessException.class)
    public void testgetReadKO()  throws SQLException {
        DataSource mockDS = Mockito.mock(DataSource.class);
        doThrow(new SQLException()).when(mockDS).getConnection();
        // Exist goes before
        RelicLedger jrepo = new RelicLedger(mockDS);
        jrepo.setDataSource(mockDS);
        jrepo.read("xx");
    }
    
    @Test(expected = FeatureAccessException.class)
    public void testgetReadGroupKO()  throws SQLException {
        DataSource mockDS = Mockito.mock(DataSource.class);
        doThrow(new SQLException()).when(mockDS).getConnection();
        RelicLedger jrepo = new RelicLedger(mockDS);
        jrepo.setDataSource(mockDS);
        jrepo.readGroup("xx");
    }
    
    @Test(expected = FeatureAccessException.class)
    public void testCreateKO()  throws SQLException {
        DataSource mockDS = Mockito.mock(DataSource.class);
        doThrow(new SQLException()).when(mockDS).getConnection();
        RelicLedger jrepo = new RelicLedger(mockDS);
        jrepo.setDataSource(mockDS);
        jrepo.create(new Feature("U1", true));
    }
    
    @Test(expected = FeatureAccessException.class)
    public void tesDeleteKO()  throws SQLException {
        DataSource mockDS = Mockito.mock(DataSource.class);
        doThrow(new SQLException()).when(mockDS).getConnection();
        RelicLedger jrepo = new RelicLedger(mockDS);
        jrepo.setDataSource(mockDS);
        jrepo.delete("p1");
    }
    
    @Test(expected = FeatureAccessException.class)
    public void testreadAllKO()  throws SQLException {
        DataSource mockDS = Mockito.mock(DataSource.class);
        doThrow(new SQLException()).when(mockDS).getConnection();
        RelicLedger jrepo = new RelicLedger(mockDS);
        jrepo.setDataSource(mockDS);
        jrepo.readAll();
    }
    
    @Test(expected = FeatureAccessException.class)
    public void testClearKO()  throws SQLException {
        DataSource mockDS = Mockito.mock(DataSource.class);
        doThrow(new SQLException()).when(mockDS).getConnection();
        RelicLedger jrepo = new RelicLedger(mockDS);
        jrepo.setDataSource(mockDS);
        jrepo.clear();
    }
    
    @Test(expected = FeatureAccessException.class)
    public void testUpdateKO()  throws SQLException {
        DataSource mockDS = Mockito.mock(DataSource.class);
        doThrow(new SQLException()).when(mockDS).getConnection();
        RelicLedger jrepo = new RelicLedger(mockDS);
        jrepo.setDataSource(mockDS);
        jrepo.update(new Feature("f1", true));
    }
    
    @Test(expected = FeatureAccessException.class)
    public void testReadAllGroupKO()  throws SQLException {
        DataSource mockDS = Mockito.mock(DataSource.class);
        doThrow(new SQLException()).when(mockDS).getConnection();
        RelicLedger jrepo = new RelicLedger(mockDS);
        jrepo.setDataSource(mockDS);
        jrepo.readAllGroups();
    }
    
    @Test(expected = FeatureAccessException.class)
    public void testReadGroupKO()  throws SQLException {
        DataSource mockDS = Mockito.mock(DataSource.class);
        doThrow(new SQLException()).when(mockDS).getConnection();
        RelicLedger jrepo = new RelicLedger(mockDS);
        jrepo.setDataSource(mockDS);
        jrepo.readGroup("invalid");
    }
    
    @Test(expected = FeatureAccessException.class)
    public void testexistGroupKO()  throws SQLException {
        DataSource mockDS = Mockito.mock(DataSource.class);
        doThrow(new SQLException()).when(mockDS).getConnection();
        RelicLedger jrepo = new RelicLedger(mockDS);
        jrepo.setDataSource(mockDS);
        jrepo.existGroup("invalid");
    }
    
    @Test(expected = FeatureAccessException.class)
    public void testcreateCustomKO()  throws SQLException {
        DataSource mockDS = Mockito.mock(DataSource.class);
        doThrow(new SQLException()).when(mockDS).getConnection();
        RelicLedger jrepo = new RelicLedger(mockDS);
        jrepo.setDataSource(mockDS);
        List < Property<?>> lp = new ArrayList<Property<?>>();
        lp.add(new EstateScroll("p1", "v1"));
        lp.add(new EstateScroll("p2", "v2"));
        jrepo.createCustomProperties("F1", lp);
    }
    
    @Test(expected = IllegalStateException.class)
    public void testJetDataSourceKO()  throws SQLException {
        RelicLedger jrepo = new RelicLedger(null);
        jrepo.getDataSource();
    }
    
    @Test(expected = FeatureAccessException.class)
    public void testUpdate2O()  throws SQLException {
        DataSource mockDS = Mockito.mock(DataSource.class);
        doThrow(new SQLException()).when(mockDS).getConnection();
        RelicLedger jrepo = new RelicLedger(mockDS);
        jrepo.setDataSource(mockDS);
        jrepo.update(JdbcStoreConstants.SQL_DISABLE, "F4");
    }


}
