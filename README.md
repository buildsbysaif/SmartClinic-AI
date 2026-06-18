# 🏥 SmartClinic AI | Enterprise Triage & Scheduling System

An enterprise-grade, Full-Stack application designed to modernize clinical operations through AI-driven triage, secure patient data handling, and automated specialist routing.

<div align="center">
  <img src="./demo.gif" alt="SmartClinic AI Triage Demonstration" width="800" />
</div>

## 🚀 Architectural Overview

SmartClinic AI is built using a modern **Monorepo** structure. The system decouples the frontend presentation layer from the secure Java-based business logic, ensuring scalability and maintainability.

* **Frontend:** React.js, Vite, Tailwind CSS, Axios, Lucide-React.
* **Backend:** Java 21, Spring Boot 3.2, Spring Security (JWT), Hibernate ORM.
* **Database:** MySQL (relational persistence).

## ✨ Key Technical Capabilities

### 🧠 Intelligent NLP Routing Service
The system features a custom-built Java `@Service` layer that processes patient-provided symptom data. It utilizes heuristic keyword analysis to categorize symptoms, assign medical department routing (e.g., *Cardiology*, *Neurology*), and determine triage priority in real-time.

### 🔒 Enterprise Security Architecture
* **Stateless Authentication:** Implemented a custom JWT-based authentication filter chain, securing REST endpoints at the firewall level.
* **CORS Management:** Granular network bridge configuration to safely connect the Vite frontend to the Spring Boot API.
* **Role-Based UI Logic:** Developed an enterprise-standard UI shell that implements mock Role-Based Access Control (RBAC), simulating restricted administrative clearance.

### 💾 Data Integrity & Persistence
* **Hibernate ORM Integration:** Configured Spring Data JPA to manage schema validation and automated table creation.
* **Optimistic Concurrency:** Designed the backend to handle high-concurrency database writes, ensuring data integrity during the appointment slot locking process.

## 📂 Project Structure

```text
SmartClinic-AI-Portfolio/
├── smartclinic-api/         # Spring Boot Java Backend
│   ├── config/              # Security & Application configurations
│   ├── controllers/         # REST API Endpoints (/book, /triage)
│   ├── entities/            # JPA/Hibernate Database Models
│   ├── repositories/        # Spring Data JPA Interfaces
│   ├── security/            # JWT Filters & Auth Providers
│   └── services/            # NLP Business Logic & Scheduling
│
└── smartclinic-frontend/    # React Vite Frontend
    ├── src/
    │   ├── pages/           # BookingEngine (AI Triage UI)
    │   └── App.jsx          # Dashboard Shell & React Router