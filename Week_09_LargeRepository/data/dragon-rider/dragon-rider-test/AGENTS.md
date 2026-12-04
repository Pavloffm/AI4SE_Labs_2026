# Shared testing library
`pom.xml` packages reusable test support. `src/main/` exports conformance helpers used by store modules; `src/test/` verifies those helpers against memory implementations.
MUST distinguish exported main-source fixtures from this module's own tests. A shared assertion change can affect many adapter suites.
