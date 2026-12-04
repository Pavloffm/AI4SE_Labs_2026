# Redis-backed feature/property cache
Local files: `DragonRiderCacheManagerPhoenixNest.java`.
MUST coordinate cache invalidation and serialization with the shared PhoenixNest connection; close borrowed resources without destroying shared pools unexpectedly.
