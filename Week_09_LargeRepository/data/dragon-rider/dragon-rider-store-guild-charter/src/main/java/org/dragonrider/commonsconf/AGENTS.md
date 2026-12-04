# Two-way Commons Configuration bridge
Local files: `DragonCharter.java`, `PropertyStoreGuildCharter.java`.
DragonCharter exposes a PropertyStore as configuration; PropertyStoreGuildCharter reads configuration as a store. MUST preserve prefix selection, iteration, and multivalue/type conversion in both directions.
