# Spring Tools for Coding Agents

`greeting` is the Spring Boot 4.2.0 demo for the Spring Tools for Coding Agents article. It targets Java 21 and includes Maven Wrapper 3.3.4, which pins Maven 3.10.2.

## Ask your agent about the demo

Clone this repository, then open the repository root as your coding agent's workspace with the Spring Tools plugin connected. [Spring Tools agent plugin setup](https://github.com/spring-projects/spring-tools/tree/v2.5.0/agent-plugins/spring-tools)

The `main` branch contains the invalid port, misspelled context path, invalid cron expression and old factories registration used in the article. It is designed to trigger those diagnostics. The repository example in the article adds `GreetingRepository` during the session.

## Run the application with the fixes

Use the `fixed` branch for a working application.

```sh
git clone --branch fixed https://github.com/patbaumgartner/spring-tools-for-coding-agents-spring.io.git greeting-fixed
cd greeting-fixed/greeting
./mvnw test
./mvnw spring-boot:run
```

From another terminal, call the versioned endpoint.

```sh
curl -i -H 'X-API-Version: 1' http://localhost:8080/greeting/greeting
```

The request returns HTTP 200. Omitting the version header returns HTTP 400.

## Licenses

- The demo source includes code from [Spring Tools](https://github.com/spring-projects/spring-tools) under the [Eclipse Public License 1.0](LICENSE).
- The Maven Wrapper scripts and properties are under [Apache License 2.0](greeting/.mvn/wrapper/LICENSE). See the [Maven Wrapper notice](greeting/.mvn/wrapper/NOTICE).
