# Shared JCache cache and store integration
This module owns cache-manager abstraction and provider-neutral feature/property stores. Inspect `pom.xml` for its local dependency and build configuration.
Local dependencies to inspect: `../dragon-rider-core/`, `../dragon-rider-test/`.
MUST keep provider selection outside shared store semantics. Compare reference-implementation and RavenRoost-backed tests before changing cache behavior.
Navigate: `src/` (main / test).
