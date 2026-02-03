# Java Environment Test

A Spring Boot application for testing configuration property binding behavior with different naming conventions (camelCase vs kebab-case).

## Purpose

This project demonstrates how Spring Boot binds configuration properties from `application.yml` and environment variables when using different casing styles. It helps verify that property binding works correctly across:

- `camelCase` property names
- `kebab-case` property names
- Nested property structures with mixed casing

## Requirements

- Java 17+
- Gradle 8.5+

## Running

```bash
./gradlew bootRun
```

The application prints any configuration properties that differ from the defaults defined in `application.yml`.

## Properties
You can see the full list of properties in the `application.yml` file in `src/main/resources` but below is a short list of ones that you may want to consider:
- app.camelCase
- app.kebab-case
- camelCase.camelCase
- camelCase.kabeb-case
- kebab-case.camelCase
- kebab-case.kabeb-case

## Findings
What I have discovered is that the Spring [documentation](https://docs.spring.io/spring-boot/reference/features/external-config.html#features.external-config.typesafe-configuration-properties.validation) is basically correct, except for one piece. Variables that are defined using only camelCase can be defined as environemnt variables. Spring's documentation states in its [notes](https://github.com/spring-projects/spring-boot/blob/fae35455769a9f6af8911fa9d3e984bff5070542/documentation/spring-boot-docs/src/docs/antora/modules/reference/pages/features/external-config.adoc#L1347) about `@Value` and relaxed binding that a variable named `demo.itemPrice` when used with `@Value` would not consider an environment variable named `DEMO_ITEMPRICE`. But that isn't the case. See a sample run below:
```bash
[0] % APP_CAMELCASE='Env' ./gradlew bootRun                         

> Task :bootRun

  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/

 :: Spring Boot ::                (v4.0.2)

2026-02-03T15:28:11.867-05:00  INFO 93614 --- [           main] com.example.demo.DemoApplication         : Starting DemoApplication using Java 17.0.16 with PID 93614 (/Users/idrake/dev/java-env-test/build/classes/java/main started by idrake in /Users/idrake/dev/java-env-test)
2026-02-03T15:28:11.868-05:00  INFO 93614 --- [           main] com.example.demo.DemoApplication         : No active profile set, falling back to 1 default profile: "default"
2026-02-03T15:28:12.126-05:00  INFO 93614 --- [           main] com.example.demo.DemoApplication         : Started DemoApplication in 0.462 seconds (process running for 0.596)
=== @Value (Kebab Canonical) Printer Differences ===
app.camelCase: Env
=== ConfigurationProperties Printer Differences ===
app.camelCase: Env
=== @Value Printer Differences ===
app.camelCase: Env
```
