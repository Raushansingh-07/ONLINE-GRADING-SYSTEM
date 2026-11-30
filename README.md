# Automated Student Grading System Using DBMS, Machine Learning & Artificial Intelligence

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![React](https://img.shields.io/badge/React-18.2-61DAFB?logo=react&logoColor=black)](https://react.dev/)
[![FastAPI](https://img.shields.io/badge/FastAPI-0.110-009688?logo=fastapi&logoColor=white)](https://fastapi.tiangolo.com/)
[![Scikit-Learn](https://img.shields.io/badge/Scikit--Learn-1.4-F7931E?logo=scikit-learn&logoColor=white)](https://scikit-learn.org/)
[![TailwindCSS](https://img.shields.io/badge/TailwindCSS-3.4-38B2AC?logo=tailwindcss&logoColor=white)](https://tailwindcss.com/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

A complete, production-ready, full-stack college project integrating **Relational Database Management Systems (DBMS in 3NF)**, an **Enterprise Java Spring Boot REST Backend**, a **Genuine Machine Learning Microservice (Random Forest Regressor & Classifier)**, and a **Modern React Dashboard UI**.

---

## 🌟 Key Highlights & Engineering Features

- **Relational DBMS (3NF)**: 11 normalized tables (`users`, `students`, `teachers`, `subjects`, `enrollments`, `marks`, `attendance`, `performance`, `predictions`, `recommendations`, `academic_years`) with foreign keys, unique composite constraints, check constraints, indexes, and analytical SQL views.
- **Automated Grading Engine**:
  $$\text{Total Marks} = \text{Internal} (20) + \text{Assignment} (10) + \text{Practical} (20) + \text{Midterm} (20) + \text{Final Exam} (30) = 100$$
  $$\text{Percentage} = \frac{\text{Total Marks}}{\text{Max Marks}} \times 100$$
  $$\text{GPA} = \frac{\sum (\text{Grade Points}_i \times \text{Credits}_i)}{\sum \text{Credits}_i}$$
  Automatically maps marks to grades ($\text{A}^+, \text{A}, \text{B}^+, \text{B}, \text{C}, \text{D}, \text{F}$), grade points ($10.0 \dots 0.0$), and pass/fail verdicts.
- **Genuine AI/ML Microservice**: FastAPI service running a trained **Random Forest Regressor & Classifier** ($R^2 = 0.978$, MAE $= 2.36$, Accuracy $= 97.33\%$). Analyzes attendance, continuous assessments, and historical trends to forecast final scores, evaluate risk tiers, and generate personalized academic remediation plans.
- **Interactive Role-Based Frontend**:
  - 👑 **Admin Portal**: Institutional KPI metrics, grade distributions, pass/backlog donut charts, student & faculty CRUD directories, and global batch ML inference.
  - 👨‍🏫 **Faculty Portal**: Live interactive gradebook with instant client preview calculations, attendance register with percentage calculation, and at-risk student monitors.
  - 🎓 **Student Portal**: Personal GPA trajectory, detailed breakdown marksheet, subject attendance bars, AI score forecasts, and official printable academic transcripts.
- **Enterprise Security & Registration**: Self-registration for students and faculty with instant profile creation, stateless JWT Authentication with BCrypt password hashing, and granular Role-Based Access Control (`ADMIN`, `TEACHER`, `STUDENT`).
- **Resilient AI Circuit Fallback**: Automatic fallback to built-in mathematical inference if the Python microservice is offline, ensuring 100% UI uptime.

---

## 🏗️ System Architecture

```
                                      ┌──────────────────────────────────────────┐
                                      │        React.js Frontend (Vite)          │
                                      │   - Admin / Teacher / Student Portals    │
                                      │   - Interactive Gradebook & Charts       │
                                      │   - Official Printable Transcripts       │
                                      └────────────────────┬─────────────────────┘
                                                           │ (Axios REST + JWT)
                                                           ▼
                                      ┌──────────────────────────────────────────┐
                                      │       Java Spring Boot 3 Backend         │
                                      │   - JWT Security & Spring Data JPA       │
                                      │   - Auto Grade Calculation Engine        │
                                      │   - REST API Controllers & Services      │
                                      └─────────────┬────────────────────────────┘
                                                    │
                        ┌───────────────────────────┴───────────────────────────┐
                        │ (JPA / Hibernate)                                     │ (HTTP POST /predict)
                        ▼                                                       ▼
        ┌───────────────────────────────┐                       ┌───────────────────────────────┐
        │  Relational Database (MySQL)  │                       │   Python FastAPI ML Service   │
        │  - 11 Normalized Tables (3NF) │                       │  - Random Forest Regressor    │
        │  - Constraints & SQL Views    │                       │  - Random Forest Classifier   │
        │  - Composite B-Tree Indexes   │                       │  - AI Recommender Engine      │
        └───────────────────────────────┘                       └───────────────────────────────┘
```

---

## ⚡ 1-Click Demo Accounts

| Role | Username / Email | Password | Access Capabilities |
| :--- | :--- | :--- | :--- |
| **Administrator** | `admin@example.com` | `admin123` | Full college analytics, manage students, faculty, subjects, run global AI inference. |
| **Teacher / Faculty** | `teacher@example.com` | `teacher123` | Interactive marks gradebook, attendance register, at-risk early warning monitor. |
| **Student** | `student@example.com` | `student123` | Personal academic dashboard, marksheet, attendance, AI prediction, printable transcript. |

---

## 🚀 Quick Start Guide

### Prerequisites
- **Java JDK 17+** (or Java 21/26)
- **Python 3.10+**
- **Node.js 18+** & **npm**
- *(Optional)* **MySQL 8.0** (H2 in-memory zero-setup database is enabled by default for immediate instant start!)

---

### Step 1: Start the Python ML Microservice
```bash
cd ml-service
pip install -r requirements.txt
python -m uvicorn app:app --host 127.0.0.1 --port 5001 --reload
```
*The ML service starts at `http://127.0.0.1:5001` (API docs at `http://127.0.0.1:5001/docs`).*

---

### Step 2: Start the Java Spring Boot Backend
```bash
cd backend
mvn spring-boot:run
```
*The Spring Boot server starts at `http://localhost:8080` and automatically populates the seed database with 25 students, 6 teachers, 8 subjects, and multi-semester academic records.*

*(To connect to local MySQL instead, run with `mvn spring-boot:run -Dspring-boot.run.profiles=mysql`).*

---

### Step 3: Start the React Frontend
```bash
cd frontend
npm install
npm run dev
```
*Open your browser at `http://localhost:5173` to explore the application!*

---

## 📊 Database Schema & SQL Scripts

| File | Description |
| :--- | :--- |
| [`database/schema.sql`](database/schema.sql) | Full 3NF schema DDL with 11 tables, constraints, indexes, and 3 analytical views. |
| [`database/seed.sql`](database/seed.sql) | Comprehensive sample dataset (25 students, 6 teachers, 8 subjects, 150 marks records). |
| [`database/queries.sql`](database/queries.sql) | 25+ SQL demonstration queries (Multi-table JOINs, CTEs, Window functions, Stored Procedures). |

---

## 📖 Comprehensive Documentation

- [📁 Entity-Relationship (ER) Diagram & Schema](docs/ER-diagram.md)
- [📁 System Architecture & Technical Specifications](docs/architecture.md)
- [📁 REST API Endpoints & Specification](docs/API-documentation.md)
- [📁 50+ College Viva & Technical Defense Questions Guide](docs/viva_questions_guide.md)

---

## 🎯 Grading Scale Configuration

| Score Range (%) | Letter Grade | Grade Points | Standing Verdict |
| :---: | :---: | :---: | :--- |
| **90 – 100** | **A+** | **10.0** | Outstanding / Distinction |
| **80 – 89** | **A** | **9.0** | Excellent / First Class with Distinction |
| **70 – 79** | **B+** | **8.0** | Very Good / First Class |
| **60 – 69** | **B** | **7.0** | Good / First Class |
| **50 – 59** | **C** | **6.0** | Average / Second Class |
| **40 – 49** | **D** | **5.0** | Pass Standard |
| **Below 40** | **F** | **0.0** | Fail / Academic Backlog |

---

## 👥 Contributors & College Capstone Details

- **Project Title**: Automated Student Grading System Using DBMS, Machine Learning and Artificial Intelligence
- **Academic Domain**: Database Management Systems, Machine Learning & Full-Stack Web Development
- **Status**: Production-Ready / Fully Verified Capstone Project
