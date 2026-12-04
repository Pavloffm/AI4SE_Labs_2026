# Authorization contracts
`AuthorizationsManager.java` supplies user/role information; `AbstractAuthorizationManager.java` provides shared helpers.
MUST preserve the separation between feature evaluation and external identity providers. Check authorization tests and sibling adapters before changing role semantics.
