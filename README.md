# Financial Document Verification Microservice

## About The Project

This project is a Spring Boot microservice designed to ingest, validate, and manage financial documents like bank statements, salary slips, and tax forms. It serves as a foundational component in a larger financial data pipeline, preparing documents for downstream processes like credit scoring and risk analysis.

The service provides secure REST API endpoints for document management and implements role-based access control:
* **Analysts** can upload new documents and retrieve extracted data.
* **Admins** have the authority to approve or reject documents after verification.

File uploads are handled asynchronously to ensure performance, with documents being securely stored in AWS S3 and their metadata managed in a PostgreSQL database.

## Tech Stack

* **Backend:** Spring Boot, Spring Security, Spring Data JPA
* **Database:** PostgreSQL
* **Authentication:** JSON Web Tokens (JWT)
* **File Storage:** Amazon Web Services (AWS) S3
* **Containerization:** Docker
