# Jersey application and HTTP-store integration
This module owns application registration, authentication/authorization filters, HTTP stores, and REST integration tests. Inspect `pom.xml` for its local dependency and build configuration.
Local dependencies to inspect: `../dragon-rider-webapi/`, `../dragon-rider-utils-json/`, `../dragon-rider-test/`.
MUST preserve authentication versus authorization boundaries and remote-store error translation. The POM overrides Surefire configuration; inspect it with embedded and IT test setup before selecting a runner.
Navigate: `src/` (main / test).
