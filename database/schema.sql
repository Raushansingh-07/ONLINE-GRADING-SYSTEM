-- =============================================================================
-- DATABASE SCHEMA: Automated Student Grading System
-- Technologies: MySQL 8.0+ / Relational DBMS
-- Description: Complete 3NF Normalized Schema with PK, FK, Constraints,
--              Indexes, Views, Triggers, and Stored Procedures.
-- =============================================================================

CREATE DATABASE IF NOT EXISTS student_grading_db;
USE student_grading_db;

-- Disable Foreign Key checks temporarily for clean setup
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS audit_logs;
DROP TABLE IF EXISTS recommendations;
DROP TABLE IF EXISTS predictions;
DROP TABLE IF EXISTS performance;
DROP TABLE IF EXISTS attendance;
DROP TABLE IF EXISTS marks;
DROP TABLE IF EXISTS enrollments;
DROP TABLE IF EXISTS subjects;
DROP TABLE IF EXISTS teachers;
DROP TABLE IF EXISTS students;
DROP TABLE IF EXISTS academic_years;
DROP TABLE IF EXISTS users;

SET FOREIGN_KEY_CHECKS = 1;

-- =============================================================================
-- 1. USERS TABLE (Authentication & Role-Based Access Control)
-- =============================================================================
CREATE TABLE users (
    user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'TEACHER', 'STUDENT') NOT NULL DEFAULT 'STUDENT',
    full_name VARCHAR(100) NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT chk_email_format CHECK (email LIKE '%_@__%.__%')
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE INDEX idx_users_role ON users(role);
CREATE INDEX idx_users_email ON users(email);

-- =============================================================================
-- 2. ACADEMIC YEARS TABLE
-- =============================================================================
CREATE TABLE academic_years (
    academic_year_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    year_code VARCHAR(20) NOT NULL UNIQUE, -- e.g., '2025-2026'
    semester INT NOT NULL,                 -- 1 to 8
    status ENUM('UPCOMING', 'ACTIVE', 'COMPLETED') NOT NULL DEFAULT 'ACTIVE',
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_semester_range CHECK (semester BETWEEN 1 AND 8),
    CONSTRAINT chk_dates CHECK (end_date >= start_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================================================
-- 3. STUDENTS TABLE
-- =============================================================================
CREATE TABLE students (
    student_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    roll_number VARCHAR(30) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone VARCHAR(20),
    department VARCHAR(50) NOT NULL DEFAULT 'Computer Science',
    semester INT NOT NULL DEFAULT 1,
    section VARCHAR(5) NOT NULL DEFAULT 'A',
    date_of_birth DATE,
    address TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_student_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    CONSTRAINT chk_student_semester CHECK (semester BETWEEN 1 AND 8)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE INDEX idx_students_roll_number ON students(roll_number);
CREATE INDEX idx_students_department_sem ON students(department, semester);

-- =============================================================================
-- 4. TEACHERS TABLE
-- =============================================================================
CREATE TABLE teachers (
    teacher_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    employee_code VARCHAR(30) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone VARCHAR(20),
    department VARCHAR(50) NOT NULL DEFAULT 'Computer Science',
    designation VARCHAR(50) NOT NULL DEFAULT 'Assistant Professor',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_teacher_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE INDEX idx_teachers_department ON teachers(department);

-- =============================================================================
-- 5. SUBJECTS / COURSES TABLE
-- =============================================================================
CREATE TABLE subjects (
    subject_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    subject_code VARCHAR(20) NOT NULL UNIQUE,
    subject_name VARCHAR(100) NOT NULL,
    credits INT NOT NULL DEFAULT 3,
    semester INT NOT NULL,
    department VARCHAR(50) NOT NULL DEFAULT 'Computer Science',
    teacher_id BIGINT,
    max_internal_marks DECIMAL(5,2) NOT NULL DEFAULT 20.00,
    max_assignment_marks DECIMAL(5,2) NOT NULL DEFAULT 10.00,
    max_practical_marks DECIMAL(5,2) NOT NULL DEFAULT 20.00,
    max_midterm_marks DECIMAL(5,2) NOT NULL DEFAULT 20.00,
    max_final_exam_marks DECIMAL(5,2) NOT NULL DEFAULT 30.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_subject_teacher FOREIGN KEY (teacher_id) REFERENCES teachers(teacher_id) ON DELETE SET NULL,
    CONSTRAINT chk_credits CHECK (credits BETWEEN 1 AND 6),
    CONSTRAINT chk_subject_semester CHECK (semester BETWEEN 1 AND 8)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE INDEX idx_subjects_code ON subjects(subject_code);
CREATE INDEX idx_subjects_semester ON subjects(semester);

-- =============================================================================
-- 6. ENROLLMENTS TABLE (Many-to-Many Bridge: Students & Subjects)
-- =============================================================================
CREATE TABLE enrollments (
    enrollment_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    subject_id BIGINT NOT NULL,
    semester INT NOT NULL,
    academic_year VARCHAR(20) NOT NULL,
    enrollment_date DATE DEFAULT (CURRENT_DATE),
    status ENUM('ENROLLED', 'COMPLETED', 'DROPPED') NOT NULL DEFAULT 'ENROLLED',
    CONSTRAINT fk_enrollment_student FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    CONSTRAINT fk_enrollment_subject FOREIGN KEY (subject_id) REFERENCES subjects(subject_id) ON DELETE CASCADE,
    CONSTRAINT uq_student_subject_year UNIQUE (student_id, subject_id, academic_year)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE INDEX idx_enrollments_student ON enrollments(student_id);
CREATE INDEX idx_enrollments_subject ON enrollments(subject_id);

-- =============================================================================
-- 7. MARKS TABLE (Component Marks & Automated Grade Calculation)
-- =============================================================================
CREATE TABLE marks (
    mark_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    subject_id BIGINT NOT NULL,
    internal_marks DECIMAL(5,2) NOT NULL DEFAULT 0.00,
    assignment_marks DECIMAL(5,2) NOT NULL DEFAULT 0.00,
    practical_marks DECIMAL(5,2) NOT NULL DEFAULT 0.00,
    midterm_marks DECIMAL(5,2) NOT NULL DEFAULT 0.00,
    final_exam_marks DECIMAL(5,2) NOT NULL DEFAULT 0.00,
    total_marks DECIMAL(5,2) NOT NULL DEFAULT 0.00,
    percentage DECIMAL(5,2) NOT NULL DEFAULT 0.00,
    grade VARCHAR(5) NOT NULL DEFAULT 'F',
    grade_point DECIMAL(4,2) NOT NULL DEFAULT 0.00,
    is_passed BOOLEAN NOT NULL DEFAULT FALSE,
    evaluated_by BIGINT,
    evaluated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_marks_student FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    CONSTRAINT fk_marks_subject FOREIGN KEY (subject_id) REFERENCES subjects(subject_id) ON DELETE CASCADE,
    CONSTRAINT fk_marks_evaluator FOREIGN KEY (evaluated_by) REFERENCES teachers(teacher_id) ON DELETE SET NULL,
    CONSTRAINT uq_student_subject_marks UNIQUE (student_id, subject_id),
    CONSTRAINT chk_internal_marks CHECK (internal_marks >= 0),
    CONSTRAINT chk_assignment_marks CHECK (assignment_marks >= 0),
    CONSTRAINT chk_practical_marks CHECK (practical_marks >= 0),
    CONSTRAINT chk_midterm_marks CHECK (midterm_marks >= 0),
    CONSTRAINT chk_final_marks CHECK (final_exam_marks >= 0),
    CONSTRAINT chk_total_marks CHECK (total_marks BETWEEN 0 AND 100)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE INDEX idx_marks_student ON marks(student_id);
CREATE INDEX idx_marks_subject ON marks(subject_id);
CREATE INDEX idx_marks_grade ON marks(grade);

-- =============================================================================
-- 8. ATTENDANCE TABLE
-- =============================================================================
CREATE TABLE attendance (
    attendance_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    subject_id BIGINT NOT NULL,
    total_classes INT NOT NULL DEFAULT 0,
    attended_classes INT NOT NULL DEFAULT 0,
    attendance_percentage DECIMAL(5,2) NOT NULL DEFAULT 0.00,
    last_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_attendance_student FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    CONSTRAINT fk_attendance_subject FOREIGN KEY (subject_id) REFERENCES subjects(subject_id) ON DELETE CASCADE,
    CONSTRAINT uq_student_subject_attendance UNIQUE (student_id, subject_id),
    CONSTRAINT chk_attended_classes CHECK (attended_classes <= total_classes),
    CONSTRAINT chk_attendance_pct CHECK (attendance_percentage BETWEEN 0 AND 100)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE INDEX idx_attendance_student ON attendance(student_id);

-- =============================================================================
-- 9. PERFORMANCE TABLE (Cumulative Semester GPA and Ranking)
-- =============================================================================
CREATE TABLE performance (
    performance_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    semester INT NOT NULL,
    total_marks DECIMAL(7,2) NOT NULL DEFAULT 0.00,
    max_marks DECIMAL(7,2) NOT NULL DEFAULT 0.00,
    percentage DECIMAL(5,2) NOT NULL DEFAULT 0.00,
    gpa DECIMAL(4,2) NOT NULL DEFAULT 0.00,
    passed_subjects INT NOT NULL DEFAULT 0,
    failed_subjects INT NOT NULL DEFAULT 0,
    class_rank INT DEFAULT NULL,
    performance_status ENUM('OUTSTANDING', 'EXCELLENT', 'GOOD', 'AVERAGE', 'NEEDS_IMPROVEMENT', 'AT_RISK') NOT NULL DEFAULT 'AVERAGE',
    last_calculated TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_performance_student FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    CONSTRAINT uq_student_semester_perf UNIQUE (student_id, semester),
    CONSTRAINT chk_gpa_range CHECK (gpa BETWEEN 0 AND 10.0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE INDEX idx_performance_student ON performance(student_id);
CREATE INDEX idx_performance_status ON performance(performance_status);
CREATE INDEX idx_performance_gpa ON performance(gpa);

-- =============================================================================
-- 10. PREDICTIONS TABLE (Machine Learning Inference Output)
-- =============================================================================
CREATE TABLE predictions (
    prediction_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    predicted_score DECIMAL(5,2) NOT NULL,
    predicted_grade VARCHAR(5) NOT NULL,
    risk_level ENUM('LOW_RISK', 'MEDIUM_RISK', 'HIGH_RISK') NOT NULL,
    confidence_score DECIMAL(5,2) DEFAULT 0.85,
    model_version VARCHAR(50) DEFAULT 'v1.0-randomforest',
    prediction_factors JSON, -- stores top feature contributors
    prediction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_prediction_student FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE INDEX idx_predictions_student ON predictions(student_id);
CREATE INDEX idx_predictions_risk ON predictions(risk_level);

-- =============================================================================
-- 11. RECOMMENDATIONS TABLE (Personalized AI Study Recommendations)
-- =============================================================================
CREATE TABLE recommendations (
    recommendation_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    prediction_id BIGINT,
    recommendation_text TEXT NOT NULL,
    recommendation_type ENUM('ATTENDANCE', 'SUBJECT_FOCUS', 'INTERNAL_MARKS', 'PRACTICAL', 'GENERAL_STUDY', 'POSITIVE_REINFORCEMENT') NOT NULL,
    priority ENUM('HIGH', 'MEDIUM', 'LOW') NOT NULL DEFAULT 'MEDIUM',
    is_read BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_rec_student FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    CONSTRAINT fk_rec_prediction FOREIGN KEY (prediction_id) REFERENCES predictions(prediction_id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE INDEX idx_recommendations_student ON recommendations(student_id);

-- =============================================================================
-- 12. AUDIT LOGS TABLE
-- =============================================================================
CREATE TABLE audit_logs (
    log_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    action VARCHAR(100) NOT NULL,
    entity_name VARCHAR(50) NOT NULL,
    entity_id BIGINT,
    details TEXT,
    ip_address VARCHAR(45),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================================================
-- 13. VIEWS FOR ANALYTICS AND COLLEGE PROJECT DEMONSTRATION
-- =============================================================================

CREATE OR REPLACE VIEW v_student_academic_summary AS
SELECT 
    s.student_id,
    s.roll_number,
    s.name AS student_name,
    s.department,
    s.semester,
    s.section,
    COALESCE(p.gpa, 0.00) AS current_gpa,
    COALESCE(p.percentage, 0.00) AS overall_percentage,
    COALESCE(p.performance_status, 'AVERAGE') AS performance_status,
    COALESCE(AVG(a.attendance_percentage), 0.00) AS avg_attendance,
    COALESCE(pr.predicted_score, 0.00) AS predicted_score,
    COALESCE(pr.predicted_grade, 'N/A') AS predicted_grade,
    COALESCE(pr.risk_level, 'LOW_RISK') AS risk_level
FROM students s
LEFT JOIN performance p ON s.student_id = p.student_id AND s.semester = p.semester
LEFT JOIN attendance a ON s.student_id = a.student_id
LEFT JOIN (
    SELECT p1.* FROM predictions p1
    INNER JOIN (
        SELECT student_id, MAX(prediction_date) AS max_date 
        FROM predictions GROUP BY student_id
    ) p2 ON p1.student_id = p2.student_id AND p1.prediction_date = p2.max_date
) pr ON s.student_id = pr.student_id
GROUP BY s.student_id, s.roll_number, s.name, s.department, s.semester, s.section, p.gpa, p.percentage, p.performance_status, pr.predicted_score, pr.predicted_grade, pr.risk_level;

CREATE OR REPLACE VIEW v_at_risk_students AS
SELECT 
    s.student_id,
    s.roll_number,
    s.name AS student_name,
    s.department,
    s.semester,
    p.gpa,
    p.percentage,
    AVG(a.attendance_percentage) AS avg_attendance,
    pr.predicted_score,
    pr.predicted_grade,
    pr.risk_level
FROM students s
LEFT JOIN performance p ON s.student_id = p.student_id AND s.semester = p.semester
LEFT JOIN attendance a ON s.student_id = a.student_id
JOIN predictions pr ON s.student_id = pr.student_id
WHERE pr.risk_level = 'HIGH_RISK' OR p.gpa < 5.0 OR a.attendance_percentage < 65.0
GROUP BY s.student_id, s.roll_number, s.name, s.department, s.semester, p.gpa, p.percentage, pr.predicted_score, pr.predicted_grade, pr.risk_level;

CREATE OR REPLACE VIEW v_subject_grade_distribution AS
SELECT 
    sub.subject_id,
    sub.subject_code,
    sub.subject_name,
    sub.semester,
    COUNT(m.mark_id) AS total_students_evaluated,
    AVG(m.total_marks) AS avg_subject_marks,
    MAX(m.total_marks) AS highest_marks,
    MIN(m.total_marks) AS lowest_marks,
    SUM(CASE WHEN m.is_passed = TRUE THEN 1 ELSE 0 END) AS passed_count,
    SUM(CASE WHEN m.is_passed = FALSE THEN 1 ELSE 0 END) AS failed_count,
    ROUND((SUM(CASE WHEN m.is_passed = TRUE THEN 1 ELSE 0 END) / COUNT(m.mark_id)) * 100, 2) AS pass_percentage
FROM subjects sub
LEFT JOIN marks m ON sub.subject_id = m.subject_id
GROUP BY sub.subject_id, sub.subject_code, sub.subject_name, sub.semester;
