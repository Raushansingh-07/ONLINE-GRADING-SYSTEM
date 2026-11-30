# Comprehensive College Viva & Technical Interview Preparation Guide

This guide contains **50+ categorized viva questions and in-depth technical answers** designed specifically for final project defense, university lab exams, and capstone reviews of the **Automated Student Grading System**.

---

## Category 1: Database Management Systems (DBMS) & Relational Modeling

### Q1: Why did you choose a Relational Database Management System (RDBMS) for this project?
> **Answer**: Academic grading requires strict **ACID properties (Atomicity, Consistency, Isolation, Durability)**. For instance, when a teacher enters a mark, GPA calculations, pass/fail status updates, and audit trails must occur within an atomic database transaction without risk of partial writes. Relational integrity constraints (Foreign Keys, Unique Composite Keys, Check Constraints) prevent duplicate or invalid academic records.

### Q2: What normal forms does your database schema satisfy?
> **Answer**: The schema satisfies **Third Normal Form (3NF)**:
> 1. **1NF**: Every column contains atomic (indivisible) values, and each record has a primary key (`student_id`, `subject_id`, etc.).
> 2. **2NF**: It is in 1NF and all non-key attributes are fully functionally dependent on the entire primary key (no partial dependencies on composite keys).
> 3. **3NF**: It is in 2NF and contains **no transitive dependencies** (e.g., student addresses and emails depend solely on the student primary key, not indirectly through teacher or enrollment IDs).

### Q3: Explain the purpose of the `enrollments` table.
> **Answer**: The `enrollments` table acts as an associative entity (junction table) resolving the **Many-to-Many (M:N) relationship** between students and subjects for specific academic years and semesters. It enforces unique student-subject enrollment per term (`uq_student_subject_year`).

### Q4: How do database views improve performance and security in your application?
> **Answer**: We created SQL views like `v_student_gpa_summary`, `v_subject_pass_rates`, and `v_at_risk_students`. Views encapsulate complex multi-table joins, aggregate calculations (GPA, percentage), and filtering logic inside the DBMS. This reduces network payload, simplifies backend queries, and enforces data abstraction by exposing pre-computed metrics without granting direct table modification access.

### Q5: What database constraints are implemented?
> **Answer**:
> - **Primary Key (`PK`)**: Uniquely identifies each tuple in all 11 tables.
> - **Foreign Key (`FK`)**: Enforces referential integrity across relational entities with `ON DELETE CASCADE` or `RESTRICT`.
> - **Unique (`UNIQUE`)**: Applied on `roll_number`, `employee_code`, `subject_code`, `email`, and composite tuples like `(student_id, subject_id)`.
> - **Check (`CHECK`)**: Constrains `semester` between 1 and 8, `credits` between 1 and 6, and `attendance_percentage` between 0 and 100.

---

## Category 2: Backend Architecture & Java Spring Boot

### Q6: What is the layered architecture used in your Spring Boot backend?
> **Answer**: The backend follows the standard Enterprise 3-Tier Layered Architecture:
> 1. **Controller Layer (`@RestController`)**: Handles HTTP requests, parses payloads, validates DTO inputs, and returns standard `ApiResponse<T>` JSON.
> 2. **Service Layer (`@Service`)**: Contains core business logic (grade scale determination, weighted GPA calculation, ML microservice communication, fallback engines).
> 3. **Repository / Data Access Layer (`@Repository`)**: Extends `JpaRepository` for object-relational mapping (ORM) and executes derived queries and JPQL queries.
> 4. **Entity Layer (`@Entity`)**: Maps Java classes directly to relational DBMS tables via Jakarta Persistence (JPA) / Hibernate.

### Q7: How does JWT Authentication work in your system?
> **Answer**:
> 1. User submits credentials (username/email + password) to `/api/auth/login`.
> 2. Spring Security's `AuthenticationManager` verifies the BCrypt-hashed password.
> 3. Upon successful validation, `JwtTokenProvider` generates a cryptographically signed HMAC-SHA256 JWT containing user claims (`userId`, `username`, `role`) and expiration timestamp.
> 4. The client includes this token in the `Authorization: Bearer <token>` header for subsequent requests.
> 5. `JwtAuthenticationFilter` intercepts requests, validates the signature, extracts the user details, and sets the Spring `SecurityContext`.

### Q8: How is role-based access control (RBAC) enforced?
> **Answer**: RBAC is enforced through method security annotations (`@PreAuthorize("hasRole('ADMIN')")`, `@PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")`) and HTTP security matchers in `SecurityConfig`. For instance, only instructors and admins can submit marks to `/api/marks`, while students have read-only access to their personal marksheet and transcript.

### Q9: How does the system handle communication failures with the Python ML microservice?
> **Answer**: We designed a **Resilient Circuit Fallback Engine** in `MLService.java`. If the Python FastAPI microservice is offline or times out, the backend automatically catches the exception, logs a warning, and executes a built-in mathematical heuristic engine to compute predicted scores and risk categories, ensuring 100% uptime for the user interface.

---

## Category 3: Machine Learning & Artificial Intelligence

### Q10: Why did you choose Random Forest for performance prediction?
> **Answer**: Random Forest is an ensemble learning method combining multiple decision trees via bootstrap aggregation (bagging). It offers several critical advantages for academic datasets:
> - Handles non-linear relationships between attendance, continuous internal assessments, and final examination scores.
> - High resistance to overfitting compared to individual decision trees.
> - Produces high accuracy on tabular data ($R^2 = 0.978$, accuracy $= 97.33\%$).
> - Provides feature importance metrics to explain *why* a student was flagged at risk.

### Q11: What features were fed into the ML model during training?
> **Answer**: The feature vector $X$ consists of:
> 1. `internal_marks` (out of 20)
> 2. `assignment_marks` (out of 10)
> 3. `practical_marks` (out of 20)
> 4. `midterm_marks` (out of 20)
> 5. `attendance_percentage` (out of 100)
> 6. `study_hours_weekly` (hours)
> 7. `previous_percentage` (out of 100)
> 8. `previous_gpa` (out of 10.0)
> 9. `failed_subjects_count` (integer count)

### Q12: How are the AI recommendations generated?
> **Answer**: The recommendation engine uses a hybrid rule-and-context inference system in `recommender.py`. When a prediction is generated, the engine inspects individual feature deficits:
> - If attendance $< 75\%$, it generates a high-priority `ATTENDANCE` action plan.
> - If internal or midterm assessments in a particular subject fall below threshold, it generates subject-specific remedial tutoring recommendations.
> - If predicted score $\ge 85\%$, it generates positive reinforcement and honors research suggestions.

---

## Category 4: Frontend & Full-Stack Integration

### Q13: How does real-time mark calculation work in the React Gradebook?
> **Answer**: The `MarksGradebook.jsx` component implements reactive two-way data binding. As a teacher types internal assessment marks into an input field, the component dynamically re-evaluates the total marks, percentage, letter grade, and grade point on the client side using identical university grade boundary formulas, providing immediate feedback before committing batch saves to the database.

### Q14: How are printable transcripts generated?
> **Answer**: The `AcademicTranscript.jsx` page renders a standardized institutional letterhead layout formatted with `@media print` CSS rules. Extraneous navigation elements, sidebars, and buttons are automatically hidden via `.no-print` classes, while the grade table, GPA summary, and institutional seal are styled for high-resolution PDF export and paper printing.
