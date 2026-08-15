# URL Shortener

A simple URL shortening service built with Spring Boot. Accepts long URLs and returns short codes/links that redirect to the original URL. Designed as a small, self-contained example using an embedded H2 database.

## Stack
- Language: Java 21
- Framework: Spring Boot 3.5.x
- Notable libraries:
  - spring-boot-starter-web (HTTP endpoints)
  - spring-boot-starter-data-jpa (persistence)
  - H2 (embedded, runtime)
  - Lombok (boilerplate reduction)

## What this is
A minimal URL shortener microservice that stores original URLs and returns compact short codes. It is suitable for local development, demos, or as a starting point for production hardening.

## Project structure
Top-level layout (key folders):
