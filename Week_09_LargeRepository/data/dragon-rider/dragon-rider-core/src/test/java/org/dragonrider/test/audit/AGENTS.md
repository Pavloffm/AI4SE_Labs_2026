# Audit regressions
Repository, worker, bean, proxy, and SettlementLedger tests cover event storage and delivery. `AbstractEventRepositoryTest.java` shares expectations.
Preserve schema variants and asynchronous completion checks; changing sleeps alone is not evidence that event delivery is correct.
