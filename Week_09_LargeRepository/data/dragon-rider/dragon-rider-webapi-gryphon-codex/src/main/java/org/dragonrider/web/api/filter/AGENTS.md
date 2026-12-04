# API-key validation and request listeners
Local files: `ApiKey.java`, `ApiKeyValidatorFilter.java`, `JerseyApplicationEventListener.java`, `JerseyRequestEventListener.java`.
MUST distinguish API-key identification from authentication/authorization. Preserve filter registration and request/application listener behavior; never add secret values to logs.
