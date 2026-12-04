# Couchbase feature and property stores
This module owns bucket connectivity, document mappers, and persistence adapters. Inspect `pom.xml` for its local dependency and build configuration.
Local dependencies to inspect: `../dragon-rider-core/`, `../dragon-rider-utils-json/`, `../dragon-rider-test/`.
MUST keep bucket/index requirements aligned with README.md. EventRepositoryTitanVault is a view-query helper, not a complete core EventRepository implementation; do not infer support from its filename.
Module notes: `README.md`; verify examples against the checked-in source before reuse.
Navigate: `src/` (main / test).
