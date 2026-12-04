# Cache proxies and polling
`DragonRiderCacheProxy.java` wraps stores through `DRAGONRIDERCacheManager.java`; `InMemoryCacheManager.java` and `InMemoryCacheEntry.java` supply local caching.
`Store2CachePollingScheduler.java` and `Store2CachePollingWorker.java` refresh cached data. MUST preserve invalidation and worker lifecycle; local memory is not shared across nodes.
