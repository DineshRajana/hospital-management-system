# Hospital Management System - Progress Log

**Date:** 2026-07-27

## Project Stack

-   Java 21
-   Spring Boot 3.5.4
-   Maven
-   PostgreSQL
-   JWT Authentication
-   Spring Security
-   Swagger/OpenAPI
-   Docker (planned)
-   Kubernetes (planned)
-   Helm (planned)
-   Terraform (planned)

## Completed Services

### 1. Auth Service

-   JWT authentication
-   Role-based authorization
-   Swagger
-   Login endpoint verified

### 2. Patient Service

-   CRUD APIs
-   Validation
-   Exception handling
-   JWT security
-   Swagger

### 3. Doctor Service

Completed: - Entity, Repository, DTO, Mapper - Service & Controller -
CRUD APIs - Validation - Global Exception Handler - PostgreSQL
integration - JWT Security - Swagger/OpenAPI - Bearer token
authorization

## Issues Resolved

1.  JWT parser configuration fixed.
2.  PostgreSQL credentials corrected.
3.  Created `hospitaldb`.
4.  Duplicate OpenAPI bean issue resolved by removing `SwaggerConfig`
    and keeping a single `OpenApiConfig`.
5.  Swagger Authorize button verified.
6.  Doctor Service successfully starts and APIs work.

## Current Status

-   Auth Service ✅
-   Patient Service ✅
-   Doctor Service ✅

## Next Session Plan

1.  Build Appointment Service.
2.  Integrate using OpenFeign.
3.  Validate Doctor and Patient.
4.  Dockerize Auth, Patient, Doctor and Appointment services.
5.  Create docker-compose.
6.  Continue with API Gateway, Eureka, Config Server, Kubernetes, Helm,
    Terraform, Jenkins, Argo CD, AWS, Prometheus and Grafana.

## Suggested Project Structure

    hospital-management-system/
      auth-service/
      patient-service/
      doctor-service/
      appointment-service/
      gateway/
      config-server/
      discovery-server/
      frontend/
      docker-compose.yml
