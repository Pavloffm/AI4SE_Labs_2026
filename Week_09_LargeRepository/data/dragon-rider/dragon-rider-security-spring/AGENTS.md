# Spring authorization adapter
This module owns external authentication and granted-role lookup for core feature checks. Inspect `pom.xml` for its local dependency and build configuration.
Local dependencies to inspect: `../dragon-rider-core/`.
MUST keep the authorization adapter separate from identity creation. Test anonymous and authenticated contexts, and clear test security state between cases.
Navigate: `src/` (main / test).
