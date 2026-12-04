# Request authentication and authorization regressions
Local files: `ApiKeyValidatorFilterTest.java`, `MockResourceClass.java`, `SecurityAuthenticationFilterTest.java`, `SecurityAuthorizationFilterTest.java`.
MUST keep malformed/missing credential, API-key, and role enforcement cases separate; preserve MockResourceClass annotations used by filter tests.
