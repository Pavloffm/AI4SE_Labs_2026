# Shared request security context
Local files: `DRAGONRIDERSecurityContextHolder.java`, `DragonRiderSecurityContext.java`.
MUST preserve principal, role, and authentication-scheme semantics. Inspect the context holder lifecycle so request state is not leaked across callers.
