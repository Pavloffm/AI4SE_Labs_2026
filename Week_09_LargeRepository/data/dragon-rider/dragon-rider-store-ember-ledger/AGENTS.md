# Archaius configuration bridge
This module owns polled configuration sources and the configuration-backed property store. Inspect `pom.xml` for its local dependency and build configuration.
Local dependencies to inspect: `../dragon-rider-store-guild-charter/`, `../dragon-rider-test/`.
MUST preserve both bridge directions: exposing core properties as a configuration source and reading configuration as a PropertyStore. The POM depends on guild-charter.
Navigate: `src/` (main / test).
