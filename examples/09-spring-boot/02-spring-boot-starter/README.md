# Spring Boot starter
---

The [Spring Boot starter](https://opentelemetry.io/docs/zero-code/java/spring-boot-starter/) is a package that you include as a dependency, and it includes a bunch of instrumentation libraries for different components in Spring. For example, an instrumentation for Spring WebMVC for incoming HTTP requests, Spring Web for RestTemplate, JDBC, etc.

You configure it declaratively using the `application.yaml` file. I think this is the best way to instrument a Spring application.