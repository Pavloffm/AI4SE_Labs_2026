# Authentication and authorization filters
Local files: `DRAGONRIDERSecurityContextAuthenticationManager.java`, `DragonRiderAuthenticationFilter.java`, `DragonRiderAuthorizationFilter.java`.
MUST keep credential validation, request SecurityContext construction, and role enforcement distinct. Check missing/malformed credentials and deny/permit/role annotations; preserve 401 versus 403 behavior.
