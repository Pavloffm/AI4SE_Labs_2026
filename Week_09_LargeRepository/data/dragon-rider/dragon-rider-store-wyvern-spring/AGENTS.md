# Elasticsearch-backed persistence
This module owns connection modes, JSON converters, query builder, and feature/property/event stores. Inspect `pom.xml` for its local dependency and build configuration.
Local dependencies to inspect: `../dragon-rider-core/`, `../dragon-rider-test/`.
MUST keep converters, query fields, and store behavior aligned. Tests include an embedded node helper that writes a data directory; inspect cleanup and resource settings before running it.
Navigate: `src/` (main / test).
