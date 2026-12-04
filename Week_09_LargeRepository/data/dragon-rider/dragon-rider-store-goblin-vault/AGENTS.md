# HBase-backed persistence
This module owns connection/table administration, column-family mapping, and domain stores. Inspect `pom.xml` for its local dependency and build configuration.
Local dependencies to inspect: `../dragon-rider-core/`, `../dragon-rider-utils-json/`, `../dragon-rider-test/`.
MUST keep row keys, column families, and mapper fields aligned with README.MD. Connection validation contacts the configured backend; use isolated test tables for destructive operations.
Module notes: `README.MD`; verify examples against the checked-in source before reuse.
Navigate: `src/` (main / test).
