# Redis-backed cache and persistence
This module owns pooled connection, cache manager, and feature/property/event stores. Inspect `pom.xml` for its local dependency and build configuration.
Local dependencies to inspect: `../dragon-rider-core/`, `../dragon-rider-utils-json/`, `../dragon-rider-test/`.
MUST preserve connection-pool ownership and key layout. The POM binds service startup/shutdown around integration tests; do not assume unit-test execution starts the service.
Navigate: `src/` (main / test).
