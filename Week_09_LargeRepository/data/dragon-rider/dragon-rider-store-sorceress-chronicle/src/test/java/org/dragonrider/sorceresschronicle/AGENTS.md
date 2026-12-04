# Cassandra connection and store checks
Local files: `EventRepositorySorceressChronicleTest.java`, `PropertyStoreSorceressChronicleTest.java`, `RelicVaultSorceressChronicleTest.java`, `SorceressChronicleTest.java`.
MUST inspect lifecycle/service setup and SQL-named CQL fixtures before running. The POM lifecycle-plugin block is commented out, so verify how the tests obtain a backend rather than assuming automatic startup.
Ignore markers occur in `EventRepositorySorceressChronicleTest.java`, `PropertyStoreSorceressChronicleTest.java`, `RelicVaultSorceressChronicleTest.java`, `SorceressChronicleTest.java`; inspect active annotations before reporting executed coverage.
