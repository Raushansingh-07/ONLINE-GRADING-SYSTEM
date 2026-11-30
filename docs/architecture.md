# System Architecture & Technical Specifications

## 1. System High-Level Architecture

The **Automated Student Grading System** is architected as a modular, decoupled full-stack ecosystem with a **React SPA frontend**, a **Java Spring Boot enterprise backend**, a **Python FastAPI Machine Learning microservice**, and a normalized **relational DBMS engine** (MySQL / H2).

```mermaid
graph TD
    subgraph Frontend ["Frontend Layer (React 18 + Vite + TailwindCSS)"]
        UI_A[Admin Dashboard & Roster]
        UI_T[Faculty Gradebook & Attendance Register]
        UI_S[Student Dashboard & AI Prediction View]
        UI_R[Printable Academic Transcripts]
    end

    subgraph Backend ["Backend Layer (Java Spring Boot 3)"]
        AUTH[JWT Security & Role-Based Access Control]
        REST[REST API Controllers]
        CALC[Auto Grade & GPA Calculation Engine]
        SVC[Spring Data JPA Services]
        FALLBACK[Resilient Fallback AI Engine]
    end

    subgraph MLMicroservice ["Machine Learning Microservice (FastAPI + Python 3.12)"]
        FASTAPI[FastAPI REST Server :5001]
        REGRESSOR[Random Forest Regressor (Score Forecast)]
        CLASSIFIER[Random Forest Classifier (Risk Level)]
        REC_ENGINE[Rule & Context-Based AI Recommender]
    end

    subgraph Database ["Relational Database Layer (DBMS)"]
        SCHEMA[11 Normalized Tables (3NF)]
        CONSTRAINTS[PK, FK, Composite & Check Constraints]
        VIEWS[SQL Analytics Views]
        INDEXES[B-Tree Composite Indexes]
    end

    UI_A & UI_T & UI_S & UI_R -->|Axios HTTP + JWT Bearer| AUTH
    AUTH --> REST
    REST --> CALC
    CALC --> SVC
    SVC <-->|Spring Data JPA / Hibernate| Database
    SVC -->|REST HTTP POST /predict| FASTAPI
    FASTAPI --> REGRESSOR & CLASSIFIER & REC_ENGINE
    REGRESSOR & CLASSIFIER & REC_ENGINE -->|JSON Forecast & Advice| FASTAPI
    FASTAPI -->|Inference Result| SVC
    SVC -->|Syncs Prediction & Advice| Database
```

---

## 2. End-to-End Automated Workflow Pipeline

When a faculty member inputs academic marks into the gradebook:
1. **Teacher Action**: Teacher submits internal assessment, assignment, practical, midterm, and final exam marks via `/api/marks` or batch `/api/marks/batch`.
2. **Grade Calculation Engine**:
   $$\text{Total Marks} = \text{Internal} (20) + \text{Assignment} (10) + \text{Practical} (20) + \text{Midterm} (20) + \text{Final} (30)$$
   $$\text{Percentage} = \frac{\text{Total Marks}}{\text{Max Marks}} \times 100$$
   $$\text{GPA} = \frac{\sum (\text{Grade Points}_i \times \text{Credits}_i)}{\sum \text{Credits}_i}$$
   The grade ($\text{A}^+, \text{A}, \text{B}^+, \text{B}, \text{C}, \text{D}, \text{F}$), grade points ($10.0 \dots 0.0$), and pass/fail status are determined automatically.
3. **Database Transaction**: Mark and semester GPA records are committed to the `marks` and `performance` tables.
4. **AI/ML Trigger**: Backend packages student features (attendance percentage, internals, midterms, previous GPA, failed backlogs) and dispatches an asynchronous HTTP POST request to the **FastAPI ML Microservice** (`http://127.0.0.1:5001/predict`).
5. **Machine Learning Inference**:
   - **Random Forest Regressor**: Generates predicted final percentage score (MAE: 2.36 marks, $R^2$: 0.978).
   - **Random Forest Classifier**: Classifies risk tier (`LOW_RISK`, `MEDIUM_RISK`, `HIGH_RISK`, Accuracy: 97.33%).
   - **Personalized Recommender**: Formulates actionable study recommendations tailored to the student's specific weak subjects and attendance level.
6. **Database Persistence & Real-Time Sync**: Predictions and recommendations are saved in the `predictions` and `recommendations` tables.
7. **Frontend Dashboard Update**: The student's dashboard, teacher's early-warning monitor, and administrative analytics view reflect the latest academic scores and intervention alerts in real-time.

---

## 3. Technology Stack Summary

| Layer | Technologies Used | Key Responsibilities |
| :--- | :--- | :--- |
| **Frontend** | React 18, Vite, TailwindCSS, Chart.js, Lucide Icons, React Router | Modern, responsive role-based UI; interactive mark entry; dynamic analytics charts; official printable transcripts. |
| **Backend** | Java 17+, Spring Boot 3, Spring Security, Spring Data JPA, Hibernate, JJWT | Enterprise REST API; JWT authentication & authorization; automated grading algorithms; transactional data management; ML integration. |
| **Machine Learning** | Python 3, FastAPI, Scikit-Learn, Pandas, NumPy, Joblib | Random Forest regression & classification; feature scaling; high-accuracy predictive inference; rule-based recommendation engine. |
| **Database** | MySQL 8.0 / H2 Database | 3NF normalized schema; primary & foreign key constraints; composite indexes; SQL analytics views (`v_student_gpa_summary`, `v_subject_pass_rates`, `v_at_risk_students`). |
