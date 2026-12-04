# Cassandra-backed persistence
This module owns session setup, query builder, row mapping, and feature/property/event stores. Inspect `pom.xml` for its local dependency and build configuration.
Local dependencies to inspect: `../dragon-rider-core/`, `../dragon-rider-utils-json/`, `../dragon-rider-test/`.
MUST keep query builder, mappings, and CQL fixtures aligned. The Cassandra lifecycle-plugin block in the POM is commented out; do not assume the build starts a backend for the tests.
Navigate: `src/` (main / test).
