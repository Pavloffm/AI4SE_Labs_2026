# Audit publishing
`Event.java`, `EventBuilder.java`, `EventPublisher.java`, and `EventWorker.java` form event construction and asynchronous delivery. Thread factory and rejection handler participate in executor lifecycle.
`repository/` persists events; `proxy/` intercepts store operations; `chart/` models aggregates. Test shutdown and rejected work when changing publishing.
