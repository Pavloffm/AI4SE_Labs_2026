# AWS SSM Parameter Store property adapter
This module owns path-scoped parameter CRUD and core PropertyStore translation. Inspect `pom.xml` for its local dependency and build configuration.
Local dependencies to inspect: `../dragon-rider-core/`, `../dragon-rider-test/`.
MUST preserve parameter path validation, missing/duplicate-property translation, and pagination/batch behavior. Separate mocked tests from credential-dependent integration tests; never use production paths as fixtures.
Navigate: `src/` (main / test).
