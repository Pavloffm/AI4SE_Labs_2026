# Local conformance implementations
Memory feature/property/event/cache tests validate the shared suites; `MockRelicVault.java` and `MockPropertyStore.java` isolate helper behavior.
MUST keep mocks narrow rather than weakening a contract to match one implementation.
