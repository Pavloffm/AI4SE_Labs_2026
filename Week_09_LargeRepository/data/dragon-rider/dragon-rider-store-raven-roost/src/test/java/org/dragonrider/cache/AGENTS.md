# Ehcache manager/provider regressions
Local files: `RavenRoostCacheManagerTest.java`, `RavenRoostCacheManagerTest2.java`, `RavenRoostCacheProviderBisTest.java`, `RavenRoostCacheProviderTest.java`.
MUST keep provider and manager variants distinct and close created cache managers to prevent state leakage.
