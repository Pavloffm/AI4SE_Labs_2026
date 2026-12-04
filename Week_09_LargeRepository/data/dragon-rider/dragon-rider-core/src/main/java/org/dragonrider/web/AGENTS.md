# Web integration configuration
`ApiConfig.java` and `ApiConfigBuilder.java` configure API exposure/security; `RuneProvider.java` loads a DragonRider instance; `DragonRiderWebConstants.java` names shared web values.
Keep this core boundary independent of concrete servlet/resource implementations. Check API configuration tests and consumers in both web modules.
