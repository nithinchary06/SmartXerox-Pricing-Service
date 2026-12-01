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

## Default pricing profile
- B&W printing: ₹0.50 per page impression
- Color printing: ₹3.00 per page impression
- A4 paper: ₹0.50 per sheet
- A3 multiplier: 2.00x
- Tax: 0% (shop-configurable)

These are development defaults only. Shops can configure their own rates.

## API
See docs/API.md.

## Tests

    mvn clean verify
