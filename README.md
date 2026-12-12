# Netafim - AgroFlow Platform (`irrigation` Bounded Context)

## Overview
AgroFlow is a precision irrigation management RESTful API built with **Java 27** and **Spring Boot 4.2.0** following **Domain-Driven Design (DDD)**, **Hexagonal / Layered Architecture**, **CQRS**, and **Event-Driven Architecture** principles.

The `irrigation` bounded context manages water supply stations (`WaterStation`) and agricultural water reservation orders (`SupplyOrder`), guaranteeing single-dispatch-point exclusivity, volume consistency (`WaterVolume` value object), optimistic locking concurrency control, automatic data seeding, and bilingual (`en` / `es`) error localization.

## Main Endpoints
- **`GET /api/v1/water-stations`**: Retrieves all water supply stations, including nullable `activeOrderId` and computed `stationStatus` (`AVAILABLE` / `UNAVAILABLE`).
- **`POST /api/v1/supply-orders`**: Registers a new `PENDING` water supply order, publishes `SupplyOrderCreatedEvent` within the same transaction, deducts the reserved volume, and locks the station dispatch point.
- **OpenAPI / Swagger UI**: Available at `/swagger-ui/index.html`.

## Technical Stack
- Java 27 & Spring Boot 4.2.0
- Spring Data JPA & MySQL 8 (`agroflow_irrigation_os`)
- Bean Validation, Lombok, Springdoc OpenAPI
- Internationalization (`i18n`) supporting `Accept-Language: en` and `Accept-Language: es`

## Author
- **Name:** Eduardo Alexander Gorbeña Vargas
- **Student Code:** u202314216
