# Servlet initialization and request dispatch
Local files: `DragonRiderDispatcherServlet.java`, `DragonRiderServlet.java`.
MUST preserve how RuneProvider/DragonRider instances reach requests and sessions. Coordinate dispatch changes with controllers and both console renderers.
Navigate: `bean/` (HomeBean.java, Interval.java); `console/` (CustomMessageResolver.java, ImageProvider.java); `controller/` (AbstractController.java, AdminConsoleController.java); `embedded/` (ConsoleConstants.java, ConsoleOperations.java); `taglib/` (AbstractFeatureTag.java, FeatureTagDisable.java); `thymeleaf/` (CustomMessageResolver.java, DRAGONRIDERDialect.java); `utils/` (FileUtils.java, WebUtils.java).
