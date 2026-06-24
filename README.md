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
│   │   ├── exceptions/          # Global Error Handling
│   │   ├── repositories/        # Spring Data JPA Interfaces
│   │   ├── security/            # JWT Filters & Auth Providers
│   │   └── services/            # NLP Business Logic
│   ├── src/test/.../api/        # JUnit & Mockito Unit Tests
│   ├── .env.example             # Template for environment variables
│   └── application.properties   # Main Spring config (imports .env)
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

To set up and run this project on a local machine, please follow these steps:

### 1. Clone the repository:
```bash
git clone https://github.com/buildsbysaif/SmartClinic-AI.git
```

### 2. Database Setup:
Ensure you have MySQL Server installed and running on port `3306`.
```sql
CREATE DATABASE smartclinic_db;
```

### 3. Start the Java Backend Server:
Navigate to the backend directory and run the Maven wrapper. Hibernate will automatically connect to MySQL and generate the necessary tables.
```bash
cd smartclinic-api
./mvnw spring-boot:run
```

### 4. Start the React Frontend:
Open a new terminal window, install the dependencies, and start the Vite development server.
```bash
cd smartclinic-frontend
npm install
npm run dev
```

*The application will now be running on [http://localhost:5173](http://localhost:5173).*