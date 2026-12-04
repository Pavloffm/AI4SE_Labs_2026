# Store audit proxies
`RelicVaultAuditProxy.java` and `PropertyStoreAuditProxy.java` decorate store operations with audit publication.
MUST preserve delegate return values and exceptions; check event metadata and avoid duplicate publication when changing wrappers.
