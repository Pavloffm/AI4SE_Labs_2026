# API key, encoding, and JSON unit checks
Local files: `ApiKeyBeanTest.java`, `Base64EncodingTest.java`, `JacksonMarshallingTest.java`, `SampleDragonRiderJersey2Application.java`.
MUST preserve wire-model conversion and sample application setup; filter/, embedded/, and it/ hold distinct request/security/integration checks.
Navigate: `embedded/` (AbstractEmbeddedGrizzlyIntegrationTest.java, DRAGONRIDERIntegrationTest.java); `filter/` (ApiKeyValidatorFilterTest.java, MockResourceClass.java); `it/` (AbstractWebResourceTestIT.java, DRAGONRIDERResource2TestIT.java).
