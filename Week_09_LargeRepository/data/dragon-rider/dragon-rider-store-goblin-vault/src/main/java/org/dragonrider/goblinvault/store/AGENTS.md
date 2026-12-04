# HBase feature/property/audit persistence
Local files: `EventRepositoryGoblinVault.java`, `PropertyStoreGoblinVault.java`, `RelicVaultGoblinVault.java`.
MUST coordinate table names and column-family writes with mappers. Preserve missing/duplicate-record semantics and repository query behavior.
