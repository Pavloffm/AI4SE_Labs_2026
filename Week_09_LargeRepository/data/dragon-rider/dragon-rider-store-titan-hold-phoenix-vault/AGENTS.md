# DynamoDB feature and property stores
This module owns shared client plus feature/property clients, mappers, and table definitions. Inspect `pom.xml` for its local dependency and build configuration.
Local dependencies to inspect: `../dragon-rider-core/`, `../dragon-rider-utils-json/`, `../dragon-rider-test/`.
MUST keep key attributes in the JSON table definitions consistent with clients and mappers. Integration tests can recreate tables; use only isolated endpoints/tables and inspect their configuration first.
Navigate: `src/` (main / site / test).
