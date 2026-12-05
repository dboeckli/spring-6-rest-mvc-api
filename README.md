# Spring Framework 6: Beginner to Guru

[![Maven Build](https://github.com/dboeckli/spring-6-rest-mvc-api/actions/workflows/maven-build.yml/badge.svg)](https://github.com/dboeckli/spring-6-rest-mvc-api/actions/workflows/maven-build.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=dboeckli_spring-6-rest-mvc-api&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=dboeckli_spring-6-rest-mvc-api)
[![Coverage](https://sonarcloud.io/api/project_badges/measure?project=dboeckli_spring-6-rest-mvc-api&metric=coverage)](https://sonarcloud.io/summary/new_code?id=dboeckli_spring-6-rest-mvc-api)
[![Maintainability Rating](https://sonarcloud.io/api/project_badges/measure?project=dboeckli_spring-6-rest-mvc-api&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=dboeckli_spring-6-rest-mvc-api)
[![Reliability Rating](https://sonarcloud.io/api/project_badges/measure?project=dboeckli_spring-6-rest-mvc-api&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=dboeckli_spring-6-rest-mvc-api)
[![Security Rating](https://sonarcloud.io/api/project_badges/measure?project=dboeckli_spring-6-rest-mvc-api&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=dboeckli_spring-6-rest-mvc-api)

This is the shared library module for the Spring Framework 6 - Beginner to Guru course. It provides
the DTOs (`BeerDTO`, `CustomerDTO`, `BeerOrderDTO`, `BeerOrderLineDTO`, ...) and events
(`OrderPlacedEvent`, `DrinkRequestEvent`, `DrinkPreparedEvent`) in the package
`ch.guru.springframework.spring6restmvcapi`. The downstream Spring Boot app
[`dboeckli/spring-6-rest-mvc`](https://github.com/dboeckli/spring-6-rest-mvc) consumes this jar as a
Maven dependency from GitHub Packages.

The module is built on Java 25 with Maven (`./mvnw`). Build and test commands, the required toolchain,
and the enforced formatting (spring-javaformat + spotless) are documented in
[`AGENTS.md`](AGENTS.md).

## Sandbox (local dev environment)

The sandbox is provisioned by the opencode-sandbox-kit and runs as a Docker container. It mounts this
repo, starts the agent, and connects the IntelliJ MCP server.

Allow the kit source (GitHub without cloning):

```powershell
sbx settings set kit.allowedSources --% "[\"docker.io/\",\"github.com/dboeckli/\",\"codeberg.org/dboeckli/\"]"
```

Start a new sandbox (includes the IntelliJ, Kubernetes and Docker MCP servers):

```powershell
sbx run docker.io/domboeckli/sbx-opencode:latest `
    --skills=off `
    --static-mcp idea,k8s,docker `
    . `
    "C:\development\maven-repo:ro"
```

## Credits

Many thanks to **John Thompson** ([@springframeworkguru](https://github.com/springframeworkguru), [springframework.guru](https://springframework.guru))
for his excellent Spring Framework / Spring Boot courses on Udemy.
