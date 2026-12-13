# QuickQ – Smart Queue Management System

<p align="center">

**A Smart Digital Queue Management Platform**

Manage customer queues, book service tokens, track waiting positions, and streamline daily operations through dedicated Admin, Staff, and Customer dashboards.

</p>

---

## 🚀 Overview

QuickQ is a web-based Smart Queue Management System developed using Java 17, Spring Boot 3, and MySQL.

The platform digitizes traditional queue management by allowing customers to book service tokens online, staff members to manage queues, and administrators to monitor services and daily operations.

It aims to reduce manual queue handling, improve customer experience, and make service management more organized.

## ✨ Key Features

### 👤 Customer Module
- Customer registration and secure login.
- Book tokens for available services.
- View token history.
- Track queue positions and estimated waiting time.

### 🧑‍💼 Staff Module
- Dedicated staff dashboard.
- View queue records.
- Update token status:
    - CALLED
    - COMPLETED
    - ABSENT

### 🛡️ Admin Module
- Dedicated admin dashboard.
- Add and deactivate services.
- Create staff accounts.
- Monitor daily token summaries.
- Manage service operations.

### ⚙️ System Features
- Role-based authentication for ADMIN, STAFF, and CUSTOMER.
- BCrypt password hashing.
- Automatic database and table initialization.
- Service-wise queue position calculation.
- Estimated waiting time calculation foundation.

## 🛠️ Technology Stack

| Category | Technologies |
|---|---|
| Programming Language | Java 17 |
| Backend | Spring Boot 3 |
| Database | MySQL 8+ |
| ORM | Spring Data JPA / Hibernate |
| Security | Spring Security, BCrypt |
| Frontend | HTML, CSS, Bootstrap |
| Build Tool | Maven |
| IDE | IntelliJ IDEA |

## 🏗️ System Architecture

```mermaid
flowchart TD
    A[QuickQ Web Application]

    A --> B[Customer Panel]
    A --> C[Staff Panel]
    A --> D[Admin Panel]

    B --> E[Spring Boot Backend]
    C --> E
    D --> E

    E --> F[Spring Security]
    E --> G[Business Logic]
    G --> H[Spring Data JPA]
    H --> I[(MySQL Database)]
```

## 📸 Application Screenshots

Screenshots of the application will be added here.

| Module | Screenshot |
|---|---|
| Home Page | Coming Soon |
| Customer Dashboard | Coming Soon |
| Staff Dashboard | Coming Soon |
| Admin Dashboard | Coming Soon |
| Token Booking | Coming Soon |

## ⚙️ Installation & Setup

### Prerequisites

Install the following before running the application:

- JDK 17
- IntelliJ IDEA Community Edition
- MySQL Server 8+
- Git
- Internet connection for Maven dependencies and Bootstrap CDN

### 1. Clone the Repository

```bash
git clone https://github.com/Vedantdhewale07/QuickQ.git
```

### 2. Open the Project

Open the cloned `QuickQ` folder in IntelliJ IDEA.

### 3. Configure MySQL

Open:

`src/main/resources/application.properties`

Configure your MySQL username and password:

```properties
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

Use your own local database credentials. Do not upload real passwords to GitHub.

### 4. Start MySQL

Make sure MySQL Server is running.

The application uses the `quickq_db` database. It can be created automatically if the configured MySQL account has the required permissions.

Hibernate manages table creation and updates.

### 5. Load Maven Dependencies

In IntelliJ IDEA:

1. Open the Maven tool window.
2. Click **Reload All Maven Projects**.
3. Wait for dependencies to download.

### 6. Run the Application

Run:

`src/main/java/com/quickq/QuickqApplication.java`

### 7. Open the Application

Visit:

`http://localhost:8080`

## 🔐 Initial Admin Account

The initial application seed account is:

| Field | Value |
|---|---|
| Email | admin@quickq.com |
| Password | Admin@123 |

**Important:** Change the default password after your first login. Do not use default credentials in a production deployment.

## 🗄️ Database Information

- Database: `quickq_db`
- Database Server: MySQL 8+
- ORM: Hibernate
- Table management: Automatic through application configuration.

Six default services and one admin user are seeded at startup.

## 🔮 Future Enhancements

Potential improvements for future versions:

- Real-time queue updates.
- Email and SMS token notifications.
- QR-code-based token verification.
- Transaction-safe token sequencing.
- Service-specific staff queue filtering.
- Advanced analytics and reporting.
- Audit logging and improved security controls.
- Production-ready input validation and rate limiting.

## ⚠️ Current Implementation Notes

- Email settings are not configured by default. A valid SMTP provider is required for email delivery.
- Queue position and waiting time calculations are implemented as a foundation.
- Additional transaction safety is recommended for concurrent token bookings.
- Service-specific filtering and further security reviews are recommended before production use.

## 👨‍💻 Developer

**Vedant Dheewale**

Information Technology

## 🔗 Project Links

- **GitHub Repository:** https://github.com/Vedantdhewale07/QuickQ
- **Live Demo:** Deployment planned.

---

<p align="center">

**QuickQ – Making Queue Management Smarter, Simpler, and More Efficient.**

</p>