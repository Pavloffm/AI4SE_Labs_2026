# Dragon Rider repository

This is a multi-module Java feature-toggle library. `pom.xml` is the parent and reactor definition, not an application entry point. Follow the closest nested AGENTS.md; MUST preserve existing package names and public contracts.

## Build and verification

- The parent POM declares version 1.8.3, Java source/target 1.8, UTF-8, and shared dependency/plugin versions. MUST check the module POM before changing dependencies or compilation settings.
- From this directory, use `mvn -pl dragon-rider-core -am test` for a focused core check; substitute the affected reactor module. Use `mvn verify` for the full lifecycle only when its external services are available. These are suggested checks, not recorded successful runs.
- The POM configures separate Surefire executions: unit tests exclude `*IT.java`; integration-test includes them. Inspect module overrides and service configuration before running integration tests. Shared store conformance helpers live in `dragon-rider-test/`.
- The license plugin runs update-file-header at process-sources. MUST review any resulting source changes and retain existing Apache headers. Release/signing/deployment profiles are not ordinary validation commands.

## Module map

- `dragon-rider-core/`: DragonRider facade, feature/property contracts, strategies, XML, audit, in-memory and JDBC stores.
- `dragon-rider-test/`: reusable store/cache/audit test support, shipped as main sources.
- `dragon-rider-rune-ward/`: annotation/proxy integration and Spring XML/property injection; `dragon-rider-security-spring/`: authorization adapter.
- `dragon-rider-herald-hall/`: terminal command processor; `dragon-rider-citadel-watch/`: management beans and remote clients.
- `dragon-rider-web/`: servlet administration console, templates, tag libraries, and static assets.
- `dragon-rider-webapi/`: REST resources and wire beans; `dragon-rider-webapi-gryphon-codex/`: application, filters, HTTP stores, and API integration tests.
- `dragon-rider-utils-json/`: JSON parsers and string mappers; `dragon-rider-strategy-oracle-brew/`: rule-based strategy and rule fixtures.
- Configuration adapters: `dragon-rider-store-guild-charter/`, `dragon-rider-store-ember-ledger/`.
- Cache adapters: `dragon-rider-store-raven-roost/`, `dragon-rider-store-rune-coffer/`, `dragon-rider-store-ember-forge/`, `dragon-rider-store-storm-forge/`, `dragon-rider-store-phoenix-nest/`.
- Database/registry adapters: `dragon-rider-store-council-seal/`, `dragon-rider-store-dragon-hoard/`, `dragon-rider-store-goblin-vault/`, `dragon-rider-store-knot-weaver/`, `dragon-rider-store-shaman-scroll-v3/`, `dragon-rider-store-sorceress-chronicle/`, `dragon-rider-store-titan-vault/`, `dragon-rider-store-willow-ledger/`, `dragon-rider-store-wyvern-spring/`.
- Cloud stores: `dragon-rider-store-titan-hold-griffin-seal/`, `dragon-rider-store-titan-hold-phoenix-vault/`.
- `dragon-rider-store-spring-sky-charter/` exists but is NOT listed in the parent reactor. Inspect its POM and incomplete implementation before proposing a build command.
- `src/license/`: shared license templates, not production Java.

## Editing boundaries

Store implementations MUST retain the core feature/property/audit contracts; inspect their mapper and test support when changing persistence. Keep XML schemas, serialized fields, configuration keys, and resource consumers consistent. MUST distinguish observed behavior from stale comments or renamed integration terminology. Do not modernize unrelated adapters.

Generation coverage: every one of the 552 directories present during the crawl receives AGENTS.md. Exclusions: none; no .git metadata, generated output, or dependency directories were present. Checked-in minified assets and fonts remain covered and MUST NOT be casually rewritten.
