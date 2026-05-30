# 🌟 Panwe Astro – Containerized Zodiac & Personality Web Application

An interactive, full-stack web application that allows users to explore their zodiac signs, elements, and discover deeper behavioral metrics (such as Strengths and Blind Spots/Weaknesses) with bilingual support (English/Myanmar). 

The project follows modern enterprise standards by decoupling configuration from code and leveraging containerization.

---

## 🚀 Key Features
- **Dynamic Personality Analysis:** "Reveal Your Real Self" feature providing deep insights into personal strengths and blind spots.
- **Bilingual Interface:** Seamlessly toggles between English and Myanmar languages dynamically.
- **Automated Data Seed:** Uses a robust Spring Boot CommandLineRunner (DataLoader) to cleanly initialize the database schema.
- **Production-Ready Security:** Database credentials are completely decoupled and protected using Environment Variables rather than hardcoded profiles.

---

## 🛠 Tech Stack & Tools

| Component | Technology |
| :--- | :--- |
| **Backend Framework** | Java, Spring Boot, Spring Data JPA |
| **Database** | PostgreSQL |
| **DevOps & Infrastructure** | Docker (Containerization) |
| **Frontend** | HTML5, CSS3, JavaScript (Vanilla ES6) |
| **IDE** | IntelliJ IDEA |

---

## 🔐 Security & Configuration Best Practices
To follow security industry standards, sensitive parameters such as database passwords are encrypted/hidden out of source control. 

In application.properties:
spring.datasource.password=${DB_PASSWORD}

The actual secret token is injected safely at runtime through host environment profiles or container orchestration platforms.

---

## 📦 How to Run Locally

### 1. Prerequisites
- Java 17 or higher Installed
- Docker & Docker Desktop Installed

### 2. Configuration Setup
Before running the Spring Boot backend via IntelliJ IDEA:
1. Navigate to Run/Debug Configurations -> Edit Configurations...
2. Select PanweAstroApplication.
3. Under Environment variables, inject your localized credentials:
   DB_PASSWORD=your_actual_database_password

### 3. Docker Launch (Alternative)
If utilizing Docker environments to serve database instances, ensure your orchestration config maps the same profiles:
docker run --name panwe-postgres -e POSTGRES_PASSWORD=your_actual_database_password -p 5432:5432 -d postgres

### 4. Open Application
Once the Spring Boot server successfully boots up, open your preferred browser and navigate to:
http://localhost:8080/explore
