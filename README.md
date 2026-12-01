# SmartXerox Pricing Service

Independent microservice for configurable print pricing and quote calculations.

## Stack
- Java 17 / Spring Boot 3.4.5 / Maven
- Spring Data JPA / MySQL
- H2 for tests
- BigDecimal-based money calculations

## Run
Create the MySQL database smartxerox_pricing_db, set environment variables from .env.example, then run:

    mvn spring-boot:run

## API
See docs/API.md.

## Tests

    mvn clean verify
