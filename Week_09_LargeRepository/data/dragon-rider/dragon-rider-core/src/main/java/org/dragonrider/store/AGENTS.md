# Feature storage and JDBC
`AbstractRelicVault.java` supplies shared behavior; `InMemoryRelicVault.java` stores local state; `RelicLedger.java` persists through a DataSource.
`JdbcQueryBuilder.java`, `JdbcStoreConstants.java`, and JDBC mappers define SQL and reconstruction. `kv/` supplies shared key/value stores.
MUST preserve transaction cleanup, table-prefix/schema behavior, feature roles, and custom properties. Review DDL and JDBC regression fixtures together.
