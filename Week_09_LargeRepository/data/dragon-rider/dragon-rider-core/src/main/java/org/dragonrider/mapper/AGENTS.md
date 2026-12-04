# Persistence mapper contracts
`Mapper.java` defines conversion boundaries; `FeatureMapper.java`, `PropertyMapper.java`, and `EventMapper.java` specialize them.
Keep changes compatible with concrete JDBC, JSON, document, and cloud-store mappers in other modules.
