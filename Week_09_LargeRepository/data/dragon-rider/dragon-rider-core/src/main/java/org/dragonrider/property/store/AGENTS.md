# Property persistence
`PropertyStore.java` defines CRUD; `AbstractPropertyStore.java` supplies common behavior. `InMemoryPropertyStore.java` and `EstateLedger.java` provide memory/JDBC storage; `JdbcPropertyMapper.java` reconstructs typed values.
MUST keep type metadata and XML import/export intact. Check schema and prefix regressions for JDBC changes.
