# XML schemas and JDBC DDL
Versioned dragon-rider XSD files define configuration formats. `schema-ddl.sql`, `schema-ddl-db2.sql`, and `schema-drop.sql` define database setup/teardown.
MUST preserve older schema versions and coordinate DDL changes with query builders and schema/prefix tests; destructive SQL is fixture/setup material, not a routine command.
