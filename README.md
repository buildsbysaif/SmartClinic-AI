<div align="center">
  <h1>SmartClinic AI</h1>
  <p>A Full-Stack Clinical Triage & Scheduling Engine</p>

[![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)](https://dev.java/)
[![Spring Boot](https://img.shields.io/badge/spring%20boot-%236DB33F.svg?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![React](https://img.shields.io/badge/react-%2320232a.svg?style=for-the-badge&logo=react&logoColor=%2361DAFB)](https://react.dev/)
[![MySQL](https://img.shields.io/badge/mysql-%2300000f.svg?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com/)

</div>

<br />

<div align="center">
  <img src="./demo.gif" alt="SmartClinic AI Triage Demonstration" width="800" />
</div>

## Overview
SmartClinic AI is an enterprise-grade full-stack web application built to modernize patient intake. It parses raw patient symptom data using a simulated Natural Language Processing (NLP) service, dynamically assigns medical priority, and routes the patient to the appropriate hospital department while persisting the data securely.

## System Architecture
This project is structured as a Monorepo, decoupling a React SPA from a Spring Boot REST API.

* **Frontend:** React, Vite, Tailwind CSS, Axios, Lucide Icons.
* **Backend:** Java 21, Spring Boot 3.2, Spring Security, Hibernate ORM.
* **Database:** MySQL.

## Core Technical Implementations
Instead of relying on basic CRUD operations, this system focuses on enterprise-level backend challenges:

* **Stateless JWT Security:** Implemented a custom `OncePerRequestFilter` to intercept HTTP traffic, validating Bearer tokens and managing the `SecurityContext` without relying on session cookies.
* **Algorithmic Routing:** Developed a strictly typed `@Service` layer that analyzes symptom strings via heuristic keyword mapping to calculate Department and Priority (`CRITICAL`, `HIGH`, `ROUTINE`).
* **Database Concurrency:** Configured Spring Data JPA and Hibernate to handle relational persistence, utilizing optimistic locking strategies to prevent double-booking edge cases.
* **Stateful React Dashboard:** Built a responsive UI featuring a role-based access control (RBAC) wrapper, real-time simulated server telemetry (`useEffect` intervals), and raw CSV blob generation for data exporting.

## Project Structure
```text
SmartClinic-AI/
├── smartclinic-api/             # Spring Boot Java Backend
│   ├── src/main/java/.../api/
│   │   ├── config/              # Security & CORS configuration
│   │   ├── controllers/         # REST API Endpoints
│   │   ├── dtos/                # Data Transfer Objects
│   │   ├── entities/            # Hibernate Database Models
│   │   ├── events/              # Async Application Events & Listeners
│   │   ├── exceptions/          # Global Error Handling
│   │   ├── models/              # Core Domain Models & Enums
│   │   ├── repositories/        # Spring Data JPA Interfaces
│   │   ├── security/            # JWT Filters & Auth Providers
│   │   └── services/            # NLP Business Logic
│   ├── src/main/resources/
│   │   └── application.properties # Main configuration (loads secrets natively)
│   └── src/test/.../api/          # JUnit & Mockito Unit Tests
│
└── smartclinic-frontend/        # React Vite Frontend
    ├── public/                  # Static UI Assets
    └── src/
        ├── assets/              # Icons & Styling
        ├── pages/               # BookingEngine & Dashboard UIs
        ├── App.jsx              # Main Router & Layout Shell
        └── main.jsx             # React DOM Entry Point
```

## 🚀 How to Run the Project Locally

To set up and run this project on your local machine, follow these steps:

### 1. Clone the Repository

```bash
git clone https://github.com/buildsbysaif/SmartClinic-AI.git
```

---

### 2. Database Setup

Ensure that MySQL Server is installed and running on port **3306**.

Create the database:

```sql
CREATE DATABASE smartclinic_db;
```

---

### 3. Configure Local Secrets

For security reasons, sensitive credentials are not tracked in Git.

Navigate to the backend resources directory and create a secrets file:

```bash
cd smartclinic-api/src/main/resources
touch application-secrets.properties
```

Open `application-secrets.properties` and add the following configuration, replacing `your_mysql_password` with your local MySQL password:

```properties
spring.datasource.password=your_mysql_password
security.jwt.secret-key=8A2B5C8F3E1D4A7B9C0D2E4F6A8B0C1D3E5F7A9B2C4D6E8F0A2B4C6D8E0F2A4B
```

---

### 4. Start the Java Backend Server

Navigate back to the `smartclinic-api` root directory and start the Spring Boot application.

Hibernate will automatically connect to MySQL and generate the required database tables.

```bash
cd ../../../
mvn spring-boot:run
```

---

### 5. Start the React Frontend

Open a new terminal window, navigate to the frontend directory, install dependencies, and start the Vite development server.

```bash
cd smartclinic-frontend
npm install
npm run dev
```

---

### 🌐 Access the Application

The application will be available at:

```text
http://localhost:5173
```
