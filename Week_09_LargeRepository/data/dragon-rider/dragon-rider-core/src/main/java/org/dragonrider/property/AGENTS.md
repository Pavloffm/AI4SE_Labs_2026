# Typed configuration properties
`Property.java` defines typed values; `EstateScroll.java` is the string implementation. Numeric, boolean, class, date/time, and log-level subclasses own parsing and conversion.
`multi/` holds collection bases; `store/` persistence; `util/` factory and JSON representation. MUST retain string/value round trips and validation semantics when changing a subtype.
