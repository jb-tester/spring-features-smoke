# Spring Boot smoke test

  1. Import Spring Boot project
     * _Expected result_
          - project is recognized as SB one:
          - the Spring Boot run configuration is created
          - all Spring components get the gutter icons
  2. `application.properties` file: datasource configuration
      * _Expected result_
          - the datasource configuration has the gutter icon that creates the new DS
  3. Configuration properties completion in `application.properties` file: library properties
  4. Custom configuration properties completion: check in the `application.yaml ` file
  5. Configuration properties Ctrl-Click navigation: check for `my.conf.props.prop0` in `application.yaml`, for `@Value("my.conf.props.prop0")` in `com.mytests.spring.springBootSmokeTest.components.MyComponent`
  6. Spring component gutter icons: navigate to definition, to injection point, to Spring tool window (in `com.mytests.spring.springBootSmokeTest.components.MyComponent`)
  7. Spring `@Bean` methods gutters (in `com.mytests.spring.springBootSmokeTest.configs.MyConfig`) 
  8. Spring view: check the components list, check filters
  9. Controllers: check inlay actions presence
  10. Controllers: check navigation to view (`com.mytests.spring.springBootSmokeTest.web.PersonViewController`)
       * _Expected result_
           - the view is opened; the model attributes should be resolved there
  11. Controllers: check HTTP Request generation (`com.mytests.spring.springBootSmokeTest.web.PersonRestController`)
       * _Expected result_
           - the HTTP request is generated. Check URL, body
  12. Controllers: check OpenAPI Draft generation for the class (`com.mytests.spring.springBootSmokeTest.web.PersonRestController`)
       * _Expected result_
           - the draft is created, contains all mapping urls with correct attributes
  13. Controllers: check path variables (navigation, rename, inspections, intentions) (`com.mytests.spring.springBootSmokeTest.web.PersonRestController`)
      * _Expected result_
          - missing parameters are detected and created, missing variables are detected, rename works
  14. Repositories: methods creating by completion
      * _Expected result_
          - the completion is available for new method names; missing parameters are detected and added
  15. Repositories: @Query annotations
      * _Expected result_
          - JPQL is autoinjected to the annotation
  16. Events: check gutter navigation, check SpEL in @EventListener
  17. Beans: check the beans autowiring: qualified beans (see `MyComponent` class)
  18. Beans: check the beans autowiring: conditional beans (see `MyComponent` class)
  19. Run in Services view
      * _Expected result_
          - the port is displayed; Actuator tabs (Beans, Health, Mappings)
  20. Spring Diagrams test: invoke from gutter icon, from the context menu, from the Spring view toolbar
  21. Edit Starters check: add/remove some dependencies
  22. Endpoints view: check the URLs presence, check the tabs
  23. Runtime beans/request mappings: check that the components get the navigable gutter icons in runtime; check the controller mapping methods runtime gutter icons
  24. Test classes: check the URLs completion/navigation for different tests 
  25. Test classes: check the mocked beans treating
  26. Test classes: check configuration properties in test annotations 
  27. Test classes: check @RecordApplicationEvents (EventsTest)
  28. Spring Debugger tests (evaluate beans, properties; runtime gutters/ Project View icons; runtime inlays in not suspended/suspended modes; runtime db; transactions)
  29. Spring Generate... actions: 
       - new components creation (external files, same-file classes, inner classes); check all types 
       - Autowire Bean...
       - Event Listener
       - Request Mapping in controller
  30. Autowire by completion; new component creating via `Search And Autowire a Spring Bean` command
