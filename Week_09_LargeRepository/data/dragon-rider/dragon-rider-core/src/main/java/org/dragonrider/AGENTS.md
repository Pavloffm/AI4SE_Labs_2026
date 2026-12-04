# Public facade and package map
`DragonRider.java` wires feature/property stores, authorization, cache, execution context, and asynchronous audit. Changes here can affect every adapter.
`core/` defines feature contracts; `property/` typed configuration; `store/` persistence; `strategy/` evaluation; `audit/` event handling; `cache/` proxy/polling behavior.
`conf/`, `security/`, `exception/`, `mapper/`, `utils/`, and `web/` hold supporting boundaries. MUST trace facade initialization and shutdown before changing lifecycle behavior.
