# Entity-Relationship (ER) Diagram & Relational Schema Documentation

## 1. Conceptual Overview & Relational Design

The **Automated Student Grading System** is designed using **Third Normal Form (3NF)** principles to ensure data integrity, eliminate update anomalies, and support high-throughput concurrent academic transactions (mark entry, GPA calculations, and ML inference).

### Core Entities & Cardinality Relationships:
- **`users` 1 : 1 `students`**: Every student has an associated secure authentication record.
- **`users` 1 : 1 `teachers`**: Every faculty member has an associated authentication record.
- **`teachers` 1 : N `subjects`**: A teacher can instruct multiple subjects.
- **`students` M : N `subjects`** (Resolved via `enrollments`): Students register for courses per semester.
- **`students` 1 : N `marks` & `subjects` 1 : N `marks`**: Each student has a unique mark evaluation record per enrolled subject.
- **`students` 1 : N `attendance` & `subjects` 1 : N `attendance`**: Subject-wise lecture and lab attendance registers.
- **`students` 1 : N `performance`**: Semester-wise cumulative percentage, GPA, rank, and standing.
- **`students` 1 : N `predictions`**: ML Random Forest performance score forecasts and risk assessments.
- **`predictions` 1 : N `recommendations`**: AI-generated remediation action plans and study tips.

---

## 2. Mermaid Entity-Relationship Diagram

```mermaid
erDiagram
    USERS ||--o| STUDENTS : "has profile"
    USERS ||--o| TEACHERS : "has profile"
    TEACHERS ||--o{ SUBJECTS : "teaches"
    
    STUDENTS ||--o{ ENROLLMENTS : "registers"
    SUBJECTS ||--o{ ENROLLMENTS : "included in"
    
    STUDENTS ||--o{ MARKS : "receives"
    SUBJECTS ||--o{ MARKS : "evaluates"
    TEACHERS ||--o{ MARKS : "grades"
    
    STUDENTS ||--o{ ATTENDANCE : "attends"
    SUBJECTS ||--o{ ATTENDANCE : "conducted for"
    
    STUDENTS ||--o{ PERFORMANCE : "aggregates"
    
    STUDENTS ||--o{ PREDICTIONS : "evaluated by AI"
    PREDICTIONS ||--o{ RECOMMENDATIONS : "generates advice"
    
    USERS {
        bigint user_id PK
        varchar username UK
        varchar email UK
        varchar password_hash
        varchar role
        varchar full_name
        boolean is_active
        timestamp created_at
    }

    STUDENTS {
        bigint student_id PK
        bigint user_id FK
        varchar roll_number UK
        varchar name
        varchar email UK
        varchar department
        int semester
        varchar section
        date date_of_birth
    }

    TEACHERS {
        bigint teacher_id PK
        bigint user_id FK
        varchar employee_code UK
        varchar name
        varchar email UK
        varchar department
        varchar designation
    }

    SUBJECTS {
        bigint subject_id PK
        varchar subject_code UK
        varchar subject_name
        int credits
        int semester
        varchar department
        bigint teacher_id FK
        decimal max_internal_marks
        decimal max_assignment_marks
        decimal max_practical_marks
        decimal max_midterm_marks
        decimal max_final_exam_marks
    }

    ENROLLMENTS {
        bigint enrollment_id PK
        bigint student_id FK
        bigint subject_id FK
        int semester
        varchar academic_year
        date enrollment_date
        varchar status
    }

    MARKS {
        bigint mark_id PK
        bigint student_id FK
        bigint subject_id FK
        decimal internal_marks
        decimal assignment_marks
        decimal practical_marks
        decimal midterm_marks
        decimal final_exam_marks
        decimal total_marks
        decimal percentage
        varchar grade
        decimal grade_point
        boolean is_passed
        bigint evaluated_by FK
        timestamp evaluated_at
    }

    ATTENDANCE {
        bigint attendance_id PK
        bigint student_id FK
        bigint subject_id FK
        int total_classes
        int attended_classes
        decimal attendance_percentage
        timestamp last_updated
    }

    PERFORMANCE {
        bigint performance_id PK
        bigint student_id FK
        int semester
        decimal total_marks
        decimal max_marks
        decimal percentage
        decimal gpa
        int passed_subjects
        int failed_subjects
        int class_rank
        varchar performance_status
        timestamp last_calculated
    }

    PREDICTIONS {
        bigint prediction_id PK
        bigint student_id FK
        decimal predicted_score
        varchar predicted_grade
        varchar risk_level
        decimal confidence_score
        varchar model_version
        text prediction_factors
        timestamp prediction_date
    }

    RECOMMENDATIONS {
        bigint recommendation_id PK
        bigint student_id FK
        bigint prediction_id FK
        text recommendation_text
        varchar recommendation_type
        varchar priority
        boolean is_read
        timestamp created_at
    }
```

---

## 3. Database Constraints & Integrity Safeguards

1. **Primary & Foreign Key Constraints**:
   - Every table enforces single-column surrogate primary keys (`IDENTITY / AUTO_INCREMENT`).
   - Referential integrity enforced across `users`, `students`, `teachers`, `subjects`, `marks`, `attendance`, `performance`, `predictions`, and `recommendations`.
2. **Unique Composite Constraints**:
   - `uq_student_subject_marks (student_id, subject_id)`: Prevents duplicate mark records per course.
   - `uq_student_subject_attendance (student_id, subject_id)`: Enforces exactly one live attendance record per course enrollment.
   - `uq_student_semester_perf (student_id, semester)`: Guarantees unique semester GPA summaries.
3. **Database Check Constraints**:
   - `chk_student_semester`: Validates semesters $1 \le \text{semester} \le 8$.
   - `chk_subject_credits`: Credits constrained between $1 \le \text{credits} \le 6$.
   - `chk_attendance_pct`: Constrained between $0.0 \le \text{percentage} \le 100.0$.
4. **Performance Indexes**:
   - Composite index on `(student_id, semester)` for instant transcript retrieval.
   - B-Tree index on `roll_number`, `employee_code`, and `subject_code`.
   - Index on `risk_level` for immediate institutional early-warning filtering.
