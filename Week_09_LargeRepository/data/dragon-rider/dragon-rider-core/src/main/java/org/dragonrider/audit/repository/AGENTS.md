# Event persistence
`EventRepository.java` is the contract; `AbstractEventRepository.java` provides shared aggregate behavior. `InMemoryEventRepository.java` and `SettlementLedger.java` implement memory and JDBC storage.
Check query filtering, retention, hit counts, and chart aggregation against the audit tests before changing repository behavior.
