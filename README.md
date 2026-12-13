# QuickQ – Smart Queue Management System

A Spring Boot 3 / Java 17 / MySQL web application with customer, staff and admin panels.

## Requirements
- JDK 17
- IntelliJ IDEA Community
- MySQL Server 8+
- Internet connection for Maven dependencies and Bootstrap CDN

## Setup
1. Extract the ZIP and open the `QuickQ` folder in IntelliJ IDEA.
2. Open `src/main/resources/application.properties`.
3. Set `spring.datasource.username` and `spring.datasource.password` for your MySQL account.
4. Start MySQL Server.
5. In IntelliJ, open the Maven tool window and click Reload All Maven Projects.
6. Run `src/main/java/com/quickq/QuickqApplication.java`.
7. Visit http://localhost:8080

The database `quickq_db` is created automatically if the MySQL account has permission. Hibernate creates/updates the tables. Six default services and one admin user are seeded at startup.

## Initial admin login
- Email: `admin@quickq.com`
- Password: `Admin@123`

Change this password after first login before using the application beyond local development.

## Features included
- Customer registration and login with BCrypt password hashing
- Role-based login redirects for ADMIN, STAFF and CUSTOMER
- Admin dashboard, service add/deactivate, staff account creation, daily token summary
- Customer token booking and token history
- Staff queue record view and status changes (CALLED, COMPLETED, ABSENT)
- Per-service queue position and estimated wait calculation foundation

## Notes / configuration
- Email settings are left blank in `application.properties`; configure a real SMTP provider before expecting email delivery.
- The initial version uses one active service queue per service. For production, add transaction-safe token sequencing, robust validation, audit logging, rate limiting, and privacy/security review.
- Token position and wait time are currently computed from earlier active tokens; UI enhancements can expose these calculations more directly.
- Staff queue actions currently operate on token records; apply service-specific filtering for operational deployment.
