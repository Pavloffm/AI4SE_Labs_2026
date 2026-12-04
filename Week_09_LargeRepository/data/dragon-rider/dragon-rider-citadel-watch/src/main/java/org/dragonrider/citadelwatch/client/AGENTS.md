# Remote management-backed stores
Local files: `EventRepositoryCitadelWatchClient.java`, `PropertyStoreCitadelWatchClient.java`, `RelicVaultCitadelWatchClient.java`.
MUST keep feature/property/event client calls aligned with the exposed bean contract and connection lifecycle; do not silently change remote exception semantics.
