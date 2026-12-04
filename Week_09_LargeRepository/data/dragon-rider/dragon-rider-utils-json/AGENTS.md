# JSON parsers and domain/string mappers
This module owns configured object mapping and feature/property/event JSON conversion. Inspect `pom.xml` for its local dependency and build configuration.
Local dependencies to inspect: `../dragon-rider-core/`, `../dragon-rider-test/`.
MUST preserve serialized field/type compatibility and configured mapper behavior. Pair parser changes with round-trip tests rather than replacing fixtures with newly generated expectations.
Navigate: `src/` (main / test).
