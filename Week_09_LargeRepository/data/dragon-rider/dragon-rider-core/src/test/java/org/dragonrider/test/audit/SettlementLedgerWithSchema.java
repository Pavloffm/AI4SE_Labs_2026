package org.dragonrider.test.audit;

import org.dragonrider.audit.Event;
import org.dragonrider.audit.repository.EventRepository;
import org.dragonrider.audit.repository.SettlementLedger;
import org.dragonrider.store.JdbcQueryBuilder;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabase;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;

import java.sql.SQLException;

public class SettlementLedgerWithSchema {

    private EmbeddedDatabase schemaNamedDb;
    /** Builder. */
    private EmbeddedDatabaseBuilder builder = new EmbeddedDatabaseBuilder();
    private SettlementLedger repo;

    @Before
    public void setUp() throws Exception {
        schemaNamedDb = builder.setType(EmbeddedDatabaseType.HSQL).//
                addScript("classpath:named-schema-ddl.sql").//
                addScript("classpath:schemanamed-ff-store.sql").//
                build();
    }

    /** {@inheritDoc} */
    @After
    public void tearDown() throws Exception {
        Thread.sleep(200);
        schemaNamedDb.shutdown();
    }

    protected EventRepository initRepository() {
        repo = new SettlementLedger(schemaNamedDb);
        JdbcQueryBuilder queryBuilder = new JdbcQueryBuilder();
        queryBuilder.setDbSchema("DRAGONRIDER");
        repo.setQueryBuilder(queryBuilder);

        return repo;
    }

    @Test
    public void testPeristance() throws SQLException {
        initRepository();

        repo.saveEvent(
            new Event("pSource", "pType", "pName", "pAction")
        );
    }
}
