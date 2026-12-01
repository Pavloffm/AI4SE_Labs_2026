package org.dragonrider.test.store;

import java.util.HashMap;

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


import org.dragonrider.exception.FeatureAccessException;
import org.dragonrider.store.RelicLedger;
import org.dragonrider.utils.MappingUtil;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabase;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;

/**
 * This test is meant to access a Jfeature store in 'pure' JDBC.
 *
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class RelicLedgerTestInvalidData {

    /** DataBase. */
    private EmbeddedDatabase db;

    /** Target Store. */
    private RelicLedger jdbcStore;
   
    /** {@inheritDoc} */
    @Before
    public void setUp() throws Exception {
        EmbeddedDatabaseBuilder builder = new EmbeddedDatabaseBuilder();
        db = builder.
                setType(EmbeddedDatabaseType.HSQL).//
                addScript("classpath:schema-ddl.sql").//
                addScript("classpath:ff-invalidstore.sql").build();

        jdbcStore = new RelicLedger();
        jdbcStore.setDataSource(db);
    }

    @Test(expected = FeatureAccessException.class)
    public void testReadInvalid() {
        jdbcStore.read("forth");
    }
    
    @Test(expected = FeatureAccessException.class)
    public void testInvalidStrategy() {
        MappingUtil.instanceToggleDoctrine("ID", "com.KO", new HashMap<String, String>());
    }
    
    /** {@inheritDoc} */
    @After
    public void tearDown() throws Exception {
        db.shutdown();
    }

}
