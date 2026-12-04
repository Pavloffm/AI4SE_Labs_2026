# Domain failures
Feature, property, group, and audit exception classes distinguish missing records, duplicates, invalid types, and access failures.
MUST preserve constructors and failure categories used by stores and REST exception translation; do not collapse distinct failures into generic exceptions.
