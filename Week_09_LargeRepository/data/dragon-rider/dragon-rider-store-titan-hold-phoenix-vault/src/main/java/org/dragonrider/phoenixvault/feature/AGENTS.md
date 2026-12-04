# DynamoDB feature client, mapper, and store
Local files: `FeaturePhoenixVaultClient.java`, `FeaturePhoenixVaultMapper.java`, `RelicVaultPhoenixVault.java`.
MUST preserve key attributes and feature roles, groups, strategies, and custom properties across the client/mapper boundary. Table recreation helpers are test-only destructive operations.
