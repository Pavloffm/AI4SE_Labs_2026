# Key/value store foundation
`KeyValueDriver.java` abstracts driver operations; `KeyValueRelicVault.java`, `KeyValuePropertyStore.java`, and `KeyValueEventRepository.java` build domain stores on it.
MUST preserve key conventions, indexes, and serialized data compatibility across adapters using these base classes.
