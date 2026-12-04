# Spring JDBC persistence adapters
This module owns TreasuryLedger feature storage, CustodyLedger properties, and AuditLedger events. Inspect `pom.xml` for its local dependency and build configuration.
Local dependencies to inspect: `../dragon-rider-core/`, `../dragon-rider-test/`.
MUST preserve schema/prefix handling and typed row mapping. Keep ledger queries compatible with core SQL conventions and local schema/data fixtures.
Navigate: `src/` (main / test).
