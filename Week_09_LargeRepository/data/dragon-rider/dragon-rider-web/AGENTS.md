# Servlet administration console
This module owns request dispatch, controllers, embedded rendering, templates, tag processors, and static assets. Inspect `pom.xml` for its local dependency and build configuration.
Local dependencies to inspect: `../dragon-rider-core/`.
MUST coordinate request parameters, controller context names, template bindings, and JavaScript callers. Keep the legacy embedded console distinct from the controller/template console; bundled third-party assets are not ordinary application source.
Navigate: `src/` (main / test).
