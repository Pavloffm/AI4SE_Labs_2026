# REST contracts and resources
This module owns JAX-RS resource tree, API beans, exception mapping, and shared security context. Inspect `pom.xml` for its local dependency and build configuration.
Local dependencies to inspect: `../dragon-rider-core/`, `../dragon-rider-utils-json/`.
MUST preserve routes, status codes, security annotations, and wire fields across resources and API beans. Concrete application/filter wiring and most integration tests live in the gryphon-codex sibling.
Navigate: `src/` (main).
