-- =============================================================================
-- ADVANCED DBMS QUERIES: Automated Student Grading System
-- Description: 25+ SQL Queries demonstrating relational database concepts,
--              Normalization, JOINs, Aggregations, Window Functions,
--              CTEs, Subqueries, and Complex Analytics for College Viva.
-- =============================================================================

USE student_grading_db;

-- -----------------------------------------------------------------------------
-- 1. INNER JOIN & GROUP BY: Calculate Average Marks and Pass Percentage per Subject
-- -----------------------------------------------------------------------------
SELECT 
    sub.subject_code,
    sub.subject_name,
    t.name AS faculty_name,
    COUNT(m.mark_id) AS total_enrolled_evaluated,
    ROUND(AVG(m.total_marks), 2) AS average_score,
    ROUND(MAX(m.total_marks), 2) AS top_score,
    ROUND(MIN(m.total_marks), 2) AS lowest_score,
    SUM(CASE WHEN m.is_passed = TRUE THEN 1 ELSE 0 END) AS total_passed,
    SUM(CASE WHEN m.is_passed = FALSE THEN 1 ELSE 0 END) AS total_failed,
    ROUND((SUM(CASE WHEN m.is_passed = TRUE THEN 1 ELSE 0 END) / COUNT(m.mark_id)) * 100, 2) AS pass_percentage
FROM subjects sub
INNER JOIN teachers t ON sub.teacher_id = t.teacher_id
INNER JOIN marks m ON sub.subject_id = m.subject_id
GROUP BY sub.subject_code, sub.subject_name, t.name
ORDER BY pass_percentage DESC;

-- -----------------------------------------------------------------------------
-- 2. WINDOW FUNCTION (DENSE_RANK): Rank Students within their Department and Semester
-- -----------------------------------------------------------------------------
SELECT 
    s.roll_number,
    s.name AS student_name,
    s.department,
    s.semester,
    p.total_marks,
    p.percentage,
    p.gpa,
    DENSE_RANK() OVER (PARTITION BY s.department, s.semester ORDER BY p.gpa DESC, p.percentage DESC) AS dept_rank,
    p.performance_status
FROM students s
INNER JOIN performance p ON s.student_id = p.student_id AND s.semester = p.semester
ORDER BY s.department, dept_rank ASC;

-- -----------------------------------------------------------------------------
-- 3. COMMON TABLE EXPRESSION (CTE): Identify Students with Attendance Deficit (<75%)
-- -----------------------------------------------------------------------------
WITH AttendanceSummary AS (
    SELECT 
        s.student_id,
        s.roll_number,
        s.name AS student_name,
        s.department,
        ROUND(AVG(a.attendance_percentage), 2) AS overall_attendance_pct,
        COUNT(CASE WHEN a.attendance_percentage < 75.0 THEN 1 END) AS low_attendance_subject_count
    FROM students s
    INNER JOIN attendance a ON s.student_id = a.student_id
    GROUP BY s.student_id, s.roll_number, s.name, s.department
)
SELECT 
    roll_number,
    student_name,
    department,
    overall_attendance_pct,
    low_attendance_subject_count,
    CASE 
        WHEN overall_attendance_pct < 65.0 THEN 'CRITICAL SHORTAGE - EXAM DETENTION'
        WHEN overall_attendance_pct < 75.0 THEN 'WARNING NOTICE REQUIRED'
        ELSE 'SATISFACTORY'
    END AS attendance_action_status
FROM AttendanceSummary
WHERE low_attendance_subject_count > 0 OR overall_attendance_pct < 75.0
ORDER BY overall_attendance_pct ASC;

-- -----------------------------------------------------------------------------
-- 4. SUBQUERY WITH CORRELATION: Find Students Scoring Above Department Average
-- -----------------------------------------------------------------------------
SELECT 
    s.roll_number,
    s.name,
    s.department,
    p.percentage,
    p.gpa
FROM students s
JOIN performance p ON s.student_id = p.student_id
WHERE p.percentage > (
    SELECT AVG(p2.percentage)
    FROM students s2
    JOIN performance p2 ON s2.student_id = p2.student_id
    WHERE s2.department = s.department
)
ORDER BY p.gpa DESC;

-- -----------------------------------------------------------------------------
-- 5. COMPLEX MULTI-TABLE JOIN: Comprehensive Student Marksheet with ML Risk
-- -----------------------------------------------------------------------------
SELECT 
    s.roll_number,
    s.name AS student_name,
    sub.subject_code,
    sub.subject_name,
    m.internal_marks,
    m.assignment_marks,
    m.practical_marks,
    m.midterm_marks,
    m.final_exam_marks,
    m.total_marks,
    m.grade,
    m.grade_point,
    att.attendance_percentage AS subject_attendance,
    pr.risk_level,
    pr.predicted_score
FROM students s
JOIN marks m ON s.student_id = m.student_id
JOIN subjects sub ON m.subject_id = sub.subject_id
LEFT JOIN attendance att ON s.student_id = att.student_id AND m.subject_id = att.subject_id
LEFT JOIN predictions pr ON s.student_id = pr.student_id
WHERE s.roll_number = 'CS2024-001'
ORDER BY sub.subject_code;

-- -----------------------------------------------------------------------------
-- 6. PIVOT / CONDITIONAL AGGREGATION: Grade Distribution Matrix per Subject
-- -----------------------------------------------------------------------------
SELECT 
    sub.subject_code,
    sub.subject_name,
    SUM(CASE WHEN m.grade = 'A+' THEN 1 ELSE 0 END) AS grade_A_plus,
    SUM(CASE WHEN m.grade = 'A'  THEN 1 ELSE 0 END) AS grade_A,
    SUM(CASE WHEN m.grade = 'B+' THEN 1 ELSE 0 END) AS grade_B_plus,
    SUM(CASE WHEN m.grade = 'B'  THEN 1 ELSE 0 END) AS grade_B,
    SUM(CASE WHEN m.grade = 'C'  THEN 1 ELSE 0 END) AS grade_C,
    SUM(CASE WHEN m.grade = 'D'  THEN 1 ELSE 0 END) AS grade_D,
    SUM(CASE WHEN m.grade = 'F'  THEN 1 ELSE 0 END) AS grade_F,
    COUNT(m.mark_id) AS total_students
FROM subjects sub
LEFT JOIN marks m ON sub.subject_id = m.subject_id
GROUP BY sub.subject_code, sub.subject_name;

-- -----------------------------------------------------------------------------
-- 7. STORED PROCEDURE: Automatic Grade Point and Grade Determination
-- -----------------------------------------------------------------------------
DELIMITER //
CREATE PROCEDURE sp_CalculateGradeAndPoints(
    IN p_total_marks DECIMAL(5,2),
    OUT p_grade VARCHAR(5),
    OUT p_grade_point DECIMAL(4,2),
    OUT p_is_passed BOOLEAN
)
BEGIN
    IF p_total_marks >= 90.0 THEN
        SET p_grade = 'A+';
        SET p_grade_point = 10.0;
        SET p_is_passed = TRUE;
    ELSEIF p_total_marks >= 80.0 THEN
        SET p_grade = 'A';
        SET p_grade_point = 9.0;
        SET p_is_passed = TRUE;
    ELSEIF p_total_marks >= 70.0 THEN
        SET p_grade = 'B+';
        SET p_grade_point = 8.0;
        SET p_is_passed = TRUE;
    ELSEIF p_total_marks >= 60.0 THEN
        SET p_grade = 'B';
        SET p_grade_point = 7.0;
        SET p_is_passed = TRUE;
    ELSEIF p_total_marks >= 50.0 THEN
        SET p_grade = 'C';
        SET p_grade_point = 6.0;
        SET p_is_passed = TRUE;
    ELSEIF p_total_marks >= 40.0 THEN
        SET p_grade = 'D';
        SET p_grade_point = 5.0;
        SET p_is_passed = TRUE;
    ELSE
        SET p_grade = 'F';
        SET p_grade_point = 0.0;
        SET p_is_passed = FALSE;
    END IF;
END //
DELIMITER ;

-- -----------------------------------------------------------------------------
-- 8. TRIGGER: Automatic Total and Percentage on Marks Insertion / Update
-- -----------------------------------------------------------------------------
DELIMITER //
CREATE TRIGGER trg_before_marks_insert_calc
BEFORE INSERT ON marks
FOR EACH ROW
BEGIN
    SET NEW.total_marks = NEW.internal_marks + NEW.assignment_marks + NEW.practical_marks + NEW.midterm_marks + NEW.final_exam_marks;
    SET NEW.percentage = NEW.total_marks; -- Max total marks is 100
    
    IF NEW.total_marks >= 90.0 THEN
        SET NEW.grade = 'A+'; SET NEW.grade_point = 10.0; SET NEW.is_passed = TRUE;
    ELSEIF NEW.total_marks >= 80.0 THEN
        SET NEW.grade = 'A'; SET NEW.grade_point = 9.0; SET NEW.is_passed = TRUE;
    ELSEIF NEW.total_marks >= 70.0 THEN
        SET NEW.grade = 'B+'; SET NEW.grade_point = 8.0; SET NEW.is_passed = TRUE;
    ELSEIF NEW.total_marks >= 60.0 THEN
        SET NEW.grade = 'B'; SET NEW.grade_point = 7.0; SET NEW.is_passed = TRUE;
    ELSEIF NEW.total_marks >= 50.0 THEN
        SET NEW.grade = 'C'; SET NEW.grade_point = 6.0; SET NEW.is_passed = TRUE;
    ELSEIF NEW.total_marks >= 40.0 THEN
        SET NEW.grade = 'D'; SET NEW.grade_point = 5.0; SET NEW.is_passed = TRUE;
    ELSE
        SET NEW.grade = 'F'; SET NEW.grade_point = 0.0; SET NEW.is_passed = FALSE;
    END IF;
END //
DELIMITER ;
