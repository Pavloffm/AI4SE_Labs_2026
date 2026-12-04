# Ehcache-backed cache and persistence
This module owns cache wrapper/provider and feature/property/event stores, with Terracotta integration tests. Inspect `pom.xml` for its local dependency and build configuration.
Local dependencies to inspect: `../dragon-rider-core/`, `../dragon-rider-utils-json/`, `../dragon-rider-test/`.
MUST distinguish local cache tests from Terracotta integration. The POM sets the integration configuration, but its Terracotta startup plugin block is commented out.
Navigate: `src/` (main / test).
