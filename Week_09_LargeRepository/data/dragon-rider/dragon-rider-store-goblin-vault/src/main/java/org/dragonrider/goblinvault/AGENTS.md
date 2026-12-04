# HBase connection and table administration
Local files: `GoblinVaultConnection.java`, `GoblinVaultConstants.java`.
MUST preserve column-family constants and close connection/admin resources. Validation and truncate/create helpers contact the backend; isolate test tables.
Navigate: `mapper/` (GoblinVaultEventMapper.java, GoblinVaultFeatureMapper.java); `store/` (EventRepositoryGoblinVault.java, PropertyStoreGoblinVault.java).
