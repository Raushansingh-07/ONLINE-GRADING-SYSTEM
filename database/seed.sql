-- =============================================================================
-- SEED DATA: Automated Student Grading System
-- Description: Production-grade sample data for 25+ Students, 6 Teachers,
--              8 Subjects, Enrollments, Marks, Attendance, Performance,
--              ML Predictions, and AI Recommendations.
-- Password for all demo accounts: admin123 / teacher123 / student123
-- BCrypt Hash: $2a$10$wI82t1N6l1r1hUj7N9C2/e9L7iK1sD2f3g4h5j6k7l8m9n0o1p2q
-- =============================================================================

USE student_grading_db;

-- -----------------------------------------------------------------------------
-- 1. INSERT ACADEMIC YEARS
-- -----------------------------------------------------------------------------
INSERT INTO academic_years (year_code, semester, status, start_date, end_date) VALUES
('2025-2026-SEM1', 1, 'COMPLETED', '2025-08-01', '2025-12-15'),
('2025-2026-SEM2', 2, 'COMPLETED', '2026-01-05', '2026-05-20'),
('2026-2027-SEM3', 3, 'ACTIVE',    '2026-08-01', '2026-12-15'),
('2026-2027-SEM4', 4, 'UPCOMING',  '2027-01-05', '2027-05-20');

-- -----------------------------------------------------------------------------
-- 2. INSERT USERS (Admin, Teachers, Students)
-- Default BCrypt hash represents password matching username + '123'
-- -----------------------------------------------------------------------------
INSERT INTO users (user_id, username, email, password_hash, role, full_name) VALUES
-- Admin
(1, 'admin', 'admin@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'ADMIN', 'System Administrator'),

-- Teachers
(2, 'dr_sharma', 'teacher@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'TEACHER', 'Dr. Ramesh Sharma'),
(3, 'prof_ananya', 'ananya.iyer@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'TEACHER', 'Prof. Ananya Iyer'),
(4, 'dr_vikram', 'vikram.singh@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'TEACHER', 'Dr. Vikram Singh'),
(5, 'prof_priya', 'priya.nair@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'TEACHER', 'Prof. Priya Nair'),
(6, 'dr_arun', 'arun.patel@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'TEACHER', 'Dr. Arun Patel'),
(7, 'prof_kavita', 'kavita.deshmukh@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'TEACHER', 'Prof. Kavita Deshmukh'),

-- Students (25 students)
(8,  'student', 'student@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Aarav Mehta'),
(9,  'rohan_k', 'rohan.kumar@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Rohan Kumar'),
(10, 'sneha_p', 'sneha.patil@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Sneha Patil'),
(11, 'rahul_v', 'rahul.verma@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Rahul Verma'),
(12, 'diya_s', 'diya.sen@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Diya Sen'),
(13, 'kunal_j', 'kunal.joshi@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Kunal Joshi'),
(14, 'ananya_m', 'ananya.mukherjee@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Ananya Mukherjee'),
(15, 'aditya_b', 'aditya.bose@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Aditya Bose'),
(16, 'ishita_r', 'ishita.reddy@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Ishita Reddy'),
(17, 'tanmay_g', 'tanmay.gupta@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Tanmay Gupta'),
(18, 'meera_c', 'meera.chatterjee@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Meera Chatterjee'),
(19, 'siddharth_m', 'siddharth.mishra@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Siddharth Mishra'),
(20, 'pooja_h', 'pooja.hegde@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Pooja Hegde'),
(21, 'varun_d', 'varun.dhar@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Varun Dhar'),
(22, 'neha_k', 'neha.kulkarni@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Neha Kulkarni'),
(23, 'manish_s', 'manish.saxena@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Manish Saxena'),
(24, 'riya_c', 'riya.chopra@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Riya Chopra'),
(25, 'ayush_t', 'ayush.thakur@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Ayush Thakur'),
(26, 'shreya_g', 'shreya.ghosal@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Shreya Ghosal'),
(27, 'kartik_n', 'kartik.nambiar@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Kartik Nambiar'),
(28, 'tanya_b', 'tanya.bhatia@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Tanya Bhatia'),
(29, 'harsh_p', 'harsh.pandey@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Harsh Pandey'),
(30, 'kritika_s', 'kritika.sharma@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Kritika Sharma'),
(31, 'gaurav_j', 'gaurav.jain@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Gaurav Jain'),
(32, 'swati_m', 'swati.malhotra@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iK1u2vyS', 'STUDENT', 'Swati Malhotra');

-- -----------------------------------------------------------------------------
-- 3. INSERT TEACHERS
-- -----------------------------------------------------------------------------
INSERT INTO teachers (teacher_id, user_id, employee_code, name, email, phone, department, designation) VALUES
(1, 2, 'EMP-CS-101', 'Dr. Ramesh Sharma', 'teacher@example.com', '+91 98765 43210', 'Computer Science', 'Professor & HOD'),
(2, 3, 'EMP-CS-102', 'Prof. Ananya Iyer', 'ananya.iyer@example.com', '+91 98765 43211', 'Computer Science', 'Associate Professor'),
(3, 4, 'EMP-CS-103', 'Dr. Vikram Singh', 'vikram.singh@example.com', '+91 98765 43212', 'Information Technology', 'Assistant Professor'),
(4, 5, 'EMP-CS-104', 'Prof. Priya Nair', 'priya.nair@example.com', '+91 98765 43213', 'Computer Science', 'Assistant Professor'),
(5, 6, 'EMP-CS-105', 'Dr. Arun Patel', 'arun.patel@example.com', '+91 98765 43214', 'Mathematics & AI', 'Associate Professor'),
(6, 7, 'EMP-CS-106', 'Prof. Kavita Deshmukh', 'kavita.deshmukh@example.com', '+91 98765 43215', 'Information Technology', 'Assistant Professor');

-- -----------------------------------------------------------------------------
-- 4. INSERT STUDENTS (25 Students in Semester 3)
-- -----------------------------------------------------------------------------
INSERT INTO students (student_id, user_id, roll_number, name, email, phone, department, semester, section, date_of_birth) VALUES
(1,  8,  'CS2024-001', 'Aarav Mehta', 'student@example.com', '+91 91234 56780', 'Computer Science', 3, 'A', '2004-05-14'),
(2,  9,  'CS2024-002', 'Rohan Kumar', 'rohan.kumar@example.com', '+91 91234 56781', 'Computer Science', 3, 'A', '2004-03-22'),
(3,  10, 'CS2024-003', 'Sneha Patil', 'sneha.patil@example.com', '+91 91234 56782', 'Computer Science', 3, 'A', '2004-08-19'),
(4,  11, 'CS2024-004', 'Rahul Verma', 'rahul.verma@example.com', '+91 91234 56783', 'Computer Science', 3, 'A', '2003-11-05'),
(5,  12, 'CS2024-005', 'Diya Sen', 'diya.sen@example.com', '+91 91234 56784', 'Computer Science', 3, 'A', '2004-01-30'),
(6,  13, 'CS2024-006', 'Kunal Joshi', 'kunal.joshi@example.com', '+91 91234 56785', 'Computer Science', 3, 'A', '2004-07-12'),
(7,  14, 'CS2024-007', 'Ananya Mukherjee', 'ananya.mukherjee@example.com', '+91 91234 56786', 'Computer Science', 3, 'A', '2004-09-25'),
(8,  15, 'CS2024-008', 'Aditya Bose', 'aditya.bose@example.com', '+91 91234 56787', 'Computer Science', 3, 'A', '2003-12-18'),
(9,  16, 'CS2024-009', 'Ishita Reddy', 'ishita.reddy@example.com', '+91 91234 56788', 'Information Technology', 3, 'B', '2004-04-10'),
(10, 17, 'CS2024-010', 'Tanmay Gupta', 'tanmay.gupta@example.com', '+91 91234 56789', 'Computer Science', 3, 'A', '2004-06-08'),
(11, 18, 'CS2024-011', 'Meera Chatterjee', 'meera.chatterjee@example.com', '+91 91234 56790', 'Information Technology', 3, 'B', '2004-02-17'),
(12, 19, 'CS2024-012', 'Siddharth Mishra', 'siddharth.mishra@example.com', '+91 91234 56791', 'Computer Science', 3, 'A', '2003-10-29'),
(13, 20, 'CS2024-013', 'Pooja Hegde', 'pooja.hegde@example.com', '+91 91234 56792', 'Computer Science', 3, 'A', '2004-12-04'),
(14, 21, 'CS2024-014', 'Varun Dhar', 'varun.dhar@example.com', '+91 91234 56793', 'Information Technology', 3, 'B', '2004-05-28'),
(15, 22, 'CS2024-015', 'Neha Kulkarni', 'neha.kulkarni@example.com', '+91 91234 56794', 'Computer Science', 3, 'A', '2004-03-15'),
(16, 23, 'CS2024-016', 'Manish Saxena', 'manish.saxena@example.com', '+91 91234 56795', 'Computer Science', 3, 'A', '2003-09-02'),
(17, 24, 'CS2024-017', 'Riya Chopra', 'riya.chopra@example.com', '+91 91234 56796', 'Information Technology', 3, 'B', '2004-07-21'),
(18, 25, 'CS2024-018', 'Ayush Thakur', 'ayush.thakur@example.com', '+91 91234 56797', 'Computer Science', 3, 'A', '2004-11-11'),
(19, 26, 'CS2024-019', 'Shreya Ghosal', 'shreya.ghosal@example.com', '+91 91234 56798', 'Computer Science', 3, 'A', '2004-08-03'),
(20, 27, 'CS2024-020', 'Kartik Nambiar', 'kartik.nambiar@example.com', '+91 91234 56799', 'Information Technology', 3, 'B', '2003-12-30'),
(21, 28, 'CS2024-021', 'Tanya Bhatia', 'tanya.bhatia@example.com', '+91 91234 56800', 'Computer Science', 3, 'A', '2004-04-26'),
(22, 29, 'CS2024-022', 'Harsh Pandey', 'harsh.pandey@example.com', '+91 91234 56801', 'Computer Science', 3, 'A', '2004-06-19'),
(23, 30, 'CS2024-023', 'Kritika Sharma', 'kritika.sharma@example.com', '+91 91234 56802', 'Information Technology', 3, 'B', '2004-10-09'),
(24, 31, 'CS2024-024', 'Gaurav Jain', 'gaurav.jain@example.com', '+91 91234 56803', 'Computer Science', 3, 'A', '2003-08-14'),
(25, 32, 'CS2024-025', 'Swati Malhotra', 'swati.malhotra@example.com', '+91 91234 56804', 'Computer Science', 3, 'A', '2004-01-15');

-- -----------------------------------------------------------------------------
-- 5. INSERT SUBJECTS (Semester 3 Core Courses)
-- -----------------------------------------------------------------------------
INSERT INTO subjects (subject_id, subject_code, subject_name, credits, semester, department, teacher_id, max_internal_marks, max_assignment_marks, max_practical_marks, max_midterm_marks, max_final_exam_marks) VALUES
(1, 'CS301', 'Database Management Systems', 4, 3, 'Computer Science', 1, 20.00, 10.00, 20.00, 20.00, 30.00),
(2, 'CS302', 'Data Structures & Algorithms', 4, 3, 'Computer Science', 2, 20.00, 10.00, 20.00, 20.00, 30.00),
(3, 'CS303', 'Operating Systems',            3, 3, 'Computer Science', 3, 20.00, 10.00, 20.00, 20.00, 30.00),
(4, 'CS304', 'Artificial Intelligence & ML',   4, 3, 'Computer Science', 5, 20.00, 10.00, 20.00, 20.00, 30.00),
(5, 'CS305', 'Computer Networks',             3, 3, 'Computer Science', 4, 20.00, 10.00, 20.00, 20.00, 30.00),
(6, 'CS306', 'Discrete Mathematics',          3, 3, 'Computer Science', 5, 20.00, 10.00, 20.00, 20.00, 30.00),
(7, 'IT301', 'Web Application Development',   3, 3, 'Information Technology', 6, 20.00, 10.00, 20.00, 20.00, 30.00),
(8, 'CS307', 'Software Engineering',          3, 3, 'Computer Science', 1, 20.00, 10.00, 20.00, 20.00, 30.00);

-- -----------------------------------------------------------------------------
-- 6. INSERT ENROLLMENTS (Students enrolled in Semester 3 courses)
-- -----------------------------------------------------------------------------
INSERT INTO enrollments (student_id, subject_id, semester, academic_year, status)
SELECT s.student_id, sub.subject_id, 3, '2026-2027', 'ENROLLED'
FROM students s
CROSS JOIN subjects sub
WHERE sub.subject_id IN (1, 2, 3, 4, 5, 6);

-- -----------------------------------------------------------------------------
-- 7. INSERT MARKS (Auto-graded marks for sample demonstration)
-- -----------------------------------------------------------------------------
-- Student 1: Aarav Mehta (High Performer: 90%+)
INSERT INTO marks (student_id, subject_id, internal_marks, assignment_marks, practical_marks, midterm_marks, final_exam_marks, total_marks, percentage, grade, grade_point, is_passed, evaluated_by) VALUES
(1, 1, 19.0, 9.5, 19.0, 19.0, 28.5, 95.0, 95.0, 'A+', 10.0, TRUE, 1),
(1, 2, 18.5, 9.0, 18.5, 18.0, 27.0, 91.0, 91.0, 'A+', 10.0, TRUE, 2),
(1, 3, 18.0, 9.5, 18.0, 18.5, 26.0, 90.0, 90.0, 'A+', 10.0, TRUE, 3),
(1, 4, 19.5, 10.0, 19.5, 19.0, 29.0, 97.0, 97.0, 'A+', 10.0, TRUE, 5),
(1, 5, 17.5, 8.5, 18.0, 17.5, 26.5, 88.0, 88.0, 'A',  9.0, TRUE, 4),
(1, 6, 19.0, 9.0, 19.0, 18.5, 27.5, 93.0, 93.0, 'A+', 10.0, TRUE, 5);

-- Student 2: Rohan Kumar (Solid Good: ~82%)
INSERT INTO marks (student_id, subject_id, internal_marks, assignment_marks, practical_marks, midterm_marks, final_exam_marks, total_marks, percentage, grade, grade_point, is_passed, evaluated_by) VALUES
(2, 1, 16.0, 8.0, 16.5, 16.0, 25.5, 82.0, 82.0, 'A', 9.0, TRUE, 1),
(2, 2, 17.0, 8.5, 17.0, 16.5, 26.0, 85.0, 85.0, 'A', 9.0, TRUE, 2),
(2, 3, 15.5, 8.0, 16.0, 15.0, 23.5, 78.0, 78.0, 'B+', 8.0, TRUE, 3),
(2, 4, 16.5, 8.5, 17.0, 17.0, 25.0, 84.0, 84.0, 'A', 9.0, TRUE, 5),
(2, 5, 15.0, 7.5, 15.5, 15.5, 24.5, 78.0, 78.0, 'B+', 8.0, TRUE, 4),
(2, 6, 17.0, 8.0, 16.0, 16.0, 25.0, 82.0, 82.0, 'A', 9.0, TRUE, 5);

-- Student 3: Sneha Patil (Top Ranker: ~94%)
INSERT INTO marks (student_id, subject_id, internal_marks, assignment_marks, practical_marks, midterm_marks, final_exam_marks, total_marks, percentage, grade, grade_point, is_passed, evaluated_by) VALUES
(3, 1, 19.0, 10.0, 19.5, 19.0, 28.5, 96.0, 96.0, 'A+', 10.0, TRUE, 1),
(3, 2, 19.5, 9.5, 19.0, 19.0, 28.0, 95.0, 95.0, 'A+', 10.0, TRUE, 2),
(3, 3, 18.5, 9.0, 18.5, 18.0, 27.0, 91.0, 91.0, 'A+', 10.0, TRUE, 3),
(3, 4, 20.0, 10.0, 20.0, 19.5, 29.5, 99.0, 99.0, 'A+', 10.0, TRUE, 5),
(3, 5, 18.0, 9.0, 18.0, 18.0, 27.0, 90.0, 90.0, 'A+', 10.0, TRUE, 4),
(3, 6, 19.0, 9.5, 18.5, 18.5, 28.5, 94.0, 94.0, 'A+', 10.0, TRUE, 5);

-- Student 4: Rahul Verma (At-Risk Student: ~42%, Low Attendance, Failed 2 subjects)
INSERT INTO marks (student_id, subject_id, internal_marks, assignment_marks, practical_marks, midterm_marks, final_exam_marks, total_marks, percentage, grade, grade_point, is_passed, evaluated_by) VALUES
(4, 1, 8.0,  3.5, 9.0,  7.5, 10.0, 38.0, 38.0, 'F', 0.0, FALSE, 1),
(4, 2, 9.0,  4.0, 10.0, 8.0, 11.0, 42.0, 42.0, 'D', 5.0, TRUE, 2),
(4, 3, 7.5,  3.0, 8.5,  6.5, 9.5,  35.0, 35.0, 'F', 0.0, FALSE, 3),
(4, 4, 10.0, 5.0, 11.0, 9.0, 14.0, 49.0, 49.0, 'D', 5.0, TRUE, 5),
(4, 5, 9.5,  4.5, 10.0, 8.5, 13.5, 46.0, 46.0, 'D', 5.0, TRUE, 4),
(4, 6, 8.5,  4.0, 9.0,  8.0, 11.5, 41.0, 41.0, 'D', 5.0, TRUE, 5);

-- Populate remaining students with realistic diverse distributions
INSERT INTO marks (student_id, subject_id, internal_marks, assignment_marks, practical_marks, midterm_marks, final_exam_marks, total_marks, percentage, grade, grade_point, is_passed, evaluated_by)
SELECT 
    s.student_id,
    sub.subject_id,
    ROUND(12.0 + (MOD(s.student_id * 3 + sub.subject_id, 7)), 1) AS internal_marks,
    ROUND(6.0  + (MOD(s.student_id * 2 + sub.subject_id, 4)), 1) AS assignment_marks,
    ROUND(13.0 + (MOD(s.student_id * 4 + sub.subject_id, 7)), 1) AS practical_marks,
    ROUND(12.0 + (MOD(s.student_id * 5 + sub.subject_id, 8)), 1) AS midterm_marks,
    ROUND(18.0 + (MOD(s.student_id * 7 + sub.subject_id, 12)), 1) AS final_exam_marks,
    ROUND(
        (12.0 + (MOD(s.student_id * 3 + sub.subject_id, 7))) +
        (6.0  + (MOD(s.student_id * 2 + sub.subject_id, 4))) +
        (13.0 + (MOD(s.student_id * 4 + sub.subject_id, 7))) +
        (12.0 + (MOD(s.student_id * 5 + sub.subject_id, 8))) +
        (18.0 + (MOD(s.student_id * 7 + sub.subject_id, 12))), 1
    ) AS total_marks,
    ROUND(
        (12.0 + (MOD(s.student_id * 3 + sub.subject_id, 7))) +
        (6.0  + (MOD(s.student_id * 2 + sub.subject_id, 4))) +
        (13.0 + (MOD(s.student_id * 4 + sub.subject_id, 7))) +
        (12.0 + (MOD(s.student_id * 5 + sub.subject_id, 8))) +
        (18.0 + (MOD(s.student_id * 7 + sub.subject_id, 12))), 1
    ) AS percentage,
    CASE 
        WHEN ((12.0 + (MOD(s.student_id * 3 + sub.subject_id, 7))) + (6.0 + (MOD(s.student_id * 2 + sub.subject_id, 4))) + (13.0 + (MOD(s.student_id * 4 + sub.subject_id, 7))) + (12.0 + (MOD(s.student_id * 5 + sub.subject_id, 8))) + (18.0 + (MOD(s.student_id * 7 + sub.subject_id, 12)))) >= 90 THEN 'A+'
        WHEN ((12.0 + (MOD(s.student_id * 3 + sub.subject_id, 7))) + (6.0 + (MOD(s.student_id * 2 + sub.subject_id, 4))) + (13.0 + (MOD(s.student_id * 4 + sub.subject_id, 7))) + (12.0 + (MOD(s.student_id * 5 + sub.subject_id, 8))) + (18.0 + (MOD(s.student_id * 7 + sub.subject_id, 12)))) >= 80 THEN 'A'
        WHEN ((12.0 + (MOD(s.student_id * 3 + sub.subject_id, 7))) + (6.0 + (MOD(s.student_id * 2 + sub.subject_id, 4))) + (13.0 + (MOD(s.student_id * 4 + sub.subject_id, 7))) + (12.0 + (MOD(s.student_id * 5 + sub.subject_id, 8))) + (18.0 + (MOD(s.student_id * 7 + sub.subject_id, 12)))) >= 70 THEN 'B+'
        WHEN ((12.0 + (MOD(s.student_id * 3 + sub.subject_id, 7))) + (6.0 + (MOD(s.student_id * 2 + sub.subject_id, 4))) + (13.0 + (MOD(s.student_id * 4 + sub.subject_id, 7))) + (12.0 + (MOD(s.student_id * 5 + sub.subject_id, 8))) + (18.0 + (MOD(s.student_id * 7 + sub.subject_id, 12)))) >= 60 THEN 'B'
        WHEN ((12.0 + (MOD(s.student_id * 3 + sub.subject_id, 7))) + (6.0 + (MOD(s.student_id * 2 + sub.subject_id, 4))) + (13.0 + (MOD(s.student_id * 4 + sub.subject_id, 7))) + (12.0 + (MOD(s.student_id * 5 + sub.subject_id, 8))) + (18.0 + (MOD(s.student_id * 7 + sub.subject_id, 12)))) >= 50 THEN 'C'
        WHEN ((12.0 + (MOD(s.student_id * 3 + sub.subject_id, 7))) + (6.0 + (MOD(s.student_id * 2 + sub.subject_id, 4))) + (13.0 + (MOD(s.student_id * 4 + sub.subject_id, 7))) + (12.0 + (MOD(s.student_id * 5 + sub.subject_id, 8))) + (18.0 + (MOD(s.student_id * 7 + sub.subject_id, 12)))) >= 40 THEN 'D'
        ELSE 'F'
    END AS grade,
    CASE 
        WHEN ((12.0 + (MOD(s.student_id * 3 + sub.subject_id, 7))) + (6.0 + (MOD(s.student_id * 2 + sub.subject_id, 4))) + (13.0 + (MOD(s.student_id * 4 + sub.subject_id, 7))) + (12.0 + (MOD(s.student_id * 5 + sub.subject_id, 8))) + (18.0 + (MOD(s.student_id * 7 + sub.subject_id, 12)))) >= 90 THEN 10.0
        WHEN ((12.0 + (MOD(s.student_id * 3 + sub.subject_id, 7))) + (6.0 + (MOD(s.student_id * 2 + sub.subject_id, 4))) + (13.0 + (MOD(s.student_id * 4 + sub.subject_id, 7))) + (12.0 + (MOD(s.student_id * 5 + sub.subject_id, 8))) + (18.0 + (MOD(s.student_id * 7 + sub.subject_id, 12)))) >= 80 THEN 9.0
        WHEN ((12.0 + (MOD(s.student_id * 3 + sub.subject_id, 7))) + (6.0 + (MOD(s.student_id * 2 + sub.subject_id, 4))) + (13.0 + (MOD(s.student_id * 4 + sub.subject_id, 7))) + (12.0 + (MOD(s.student_id * 5 + sub.subject_id, 8))) + (18.0 + (MOD(s.student_id * 7 + sub.subject_id, 12)))) >= 70 THEN 8.0
        WHEN ((12.0 + (MOD(s.student_id * 3 + sub.subject_id, 7))) + (6.0 + (MOD(s.student_id * 2 + sub.subject_id, 4))) + (13.0 + (MOD(s.student_id * 4 + sub.subject_id, 7))) + (12.0 + (MOD(s.student_id * 5 + sub.subject_id, 8))) + (18.0 + (MOD(s.student_id * 7 + sub.subject_id, 12)))) >= 60 THEN 7.0
        WHEN ((12.0 + (MOD(s.student_id * 3 + sub.subject_id, 7))) + (6.0 + (MOD(s.student_id * 2 + sub.subject_id, 4))) + (13.0 + (MOD(s.student_id * 4 + sub.subject_id, 7))) + (12.0 + (MOD(s.student_id * 5 + sub.subject_id, 8))) + (18.0 + (MOD(s.student_id * 7 + sub.subject_id, 12)))) >= 50 THEN 6.0
        WHEN ((12.0 + (MOD(s.student_id * 3 + sub.subject_id, 7))) + (6.0 + (MOD(s.student_id * 2 + sub.subject_id, 4))) + (13.0 + (MOD(s.student_id * 4 + sub.subject_id, 7))) + (12.0 + (MOD(s.student_id * 5 + sub.subject_id, 8))) + (18.0 + (MOD(s.student_id * 7 + sub.subject_id, 12)))) >= 40 THEN 5.0
        ELSE 0.0
    END AS grade_point,
    TRUE AS is_passed,
    sub.teacher_id
FROM students s
CROSS JOIN subjects sub
WHERE s.student_id > 4 AND sub.subject_id IN (1, 2, 3, 4, 5, 6);

-- -----------------------------------------------------------------------------
-- 8. INSERT ATTENDANCE
-- -----------------------------------------------------------------------------
-- Student 1: 94% attendance
INSERT INTO attendance (student_id, subject_id, total_classes, attended_classes, attendance_percentage) VALUES
(1, 1, 45, 43, 95.56),
(1, 2, 45, 42, 93.33),
(1, 3, 40, 38, 95.00),
(1, 4, 45, 44, 97.78),
(1, 5, 40, 37, 92.50),
(1, 6, 40, 38, 95.00);

-- Student 4: Rahul Verma (Low attendance - 58%)
INSERT INTO attendance (student_id, subject_id, total_classes, attended_classes, attendance_percentage) VALUES
(4, 1, 45, 25, 55.56),
(4, 2, 45, 27, 60.00),
(4, 3, 40, 22, 55.00),
(4, 4, 45, 28, 62.22),
(4, 5, 40, 23, 57.50),
(4, 6, 40, 24, 60.00);

-- Populate remaining students attendance
INSERT INTO attendance (student_id, subject_id, total_classes, attended_classes, attendance_percentage)
SELECT 
    s.student_id,
    sub.subject_id,
    45 AS total_classes,
    ROUND(32 + MOD(s.student_id * 7 + sub.subject_id, 13)) AS attended_classes,
    ROUND(((32 + MOD(s.student_id * 7 + sub.subject_id, 13)) / 45.0) * 100, 2) AS attendance_percentage
FROM students s
CROSS JOIN subjects sub
WHERE s.student_id NOT IN (1, 4) AND sub.subject_id IN (1, 2, 3, 4, 5, 6);

-- -----------------------------------------------------------------------------
-- 9. INSERT PERFORMANCE (Calculated GPA & Ranks)
-- -----------------------------------------------------------------------------
INSERT INTO performance (student_id, semester, total_marks, max_marks, percentage, gpa, passed_subjects, failed_subjects, class_rank, performance_status) VALUES
(1,  3, 552.5, 600.0, 92.08, 9.67, 6, 0, 2, 'OUTSTANDING'),
(2,  3, 489.0, 600.0, 81.50, 8.67, 6, 0, 6, 'EXCELLENT'),
(3,  3, 565.0, 600.0, 94.17, 9.83, 6, 0, 1, 'OUTSTANDING'),
(4,  3, 251.0, 600.0, 41.83, 3.33, 4, 2, 25, 'AT_RISK'),
(5,  3, 510.0, 600.0, 85.00, 8.80, 6, 0, 4, 'EXCELLENT'),
(6,  3, 462.0, 600.0, 77.00, 8.17, 6, 0, 9, 'GOOD'),
(7,  3, 530.0, 600.0, 88.33, 9.17, 6, 0, 3, 'OUTSTANDING'),
(8,  3, 440.0, 600.0, 73.33, 7.83, 6, 0, 12, 'GOOD'),
(9,  3, 495.0, 600.0, 82.50, 8.67, 6, 0, 5, 'EXCELLENT'),
(10, 3, 390.0, 600.0, 65.00, 7.00, 6, 0, 16, 'GOOD'),
(11, 3, 475.0, 600.0, 79.17, 8.33, 6, 0, 8, 'GOOD'),
(12, 3, 345.0, 600.0, 57.50, 6.17, 6, 0, 20, 'AVERAGE'),
(13, 3, 505.0, 600.0, 84.17, 8.83, 6, 0, 7, 'EXCELLENT'),
(14, 3, 420.0, 600.0, 70.00, 7.50, 6, 0, 14, 'GOOD'),
(15, 3, 455.0, 600.0, 75.83, 8.00, 6, 0, 10, 'GOOD'),
(16, 3, 310.0, 600.0, 51.67, 5.50, 5, 1, 23, 'NEEDS_IMPROVEMENT'),
(17, 3, 480.0, 600.0, 80.00, 8.50, 6, 0, 8, 'EXCELLENT'),
(18, 3, 435.0, 600.0, 72.50, 7.67, 6, 0, 13, 'GOOD'),
(19, 3, 520.0, 600.0, 86.67, 9.00, 6, 0, 4, 'OUTSTANDING'),
(20, 3, 330.0, 600.0, 55.00, 5.83, 6, 0, 21, 'AVERAGE'),
(21, 3, 468.0, 600.0, 78.00, 8.17, 6, 0, 9, 'GOOD'),
(22, 3, 415.0, 600.0, 69.17, 7.33, 6, 0, 15, 'GOOD'),
(23, 3, 490.0, 600.0, 81.67, 8.67, 6, 0, 6, 'EXCELLENT'),
(24, 3, 325.0, 600.0, 54.17, 5.67, 5, 1, 22, 'NEEDS_IMPROVEMENT'),
(25, 3, 448.0, 600.0, 74.67, 7.83, 6, 0, 11, 'GOOD');

-- -----------------------------------------------------------------------------
-- 10. INSERT ML PREDICTIONS (Initial Output from ML Model)
-- -----------------------------------------------------------------------------
INSERT INTO predictions (prediction_id, student_id, predicted_score, predicted_grade, risk_level, confidence_score, model_version, prediction_factors) VALUES
(1, 1,  93.50, 'A+', 'LOW_RISK',    0.96, 'v1.0-randomforest', '{"attendance_factor": "+0.18", "internal_marks_factor": "+0.32", "midterm_factor": "+0.25", "trend": "Positive"}'),
(2, 2,  83.20, 'A',  'LOW_RISK',    0.91, 'v1.0-randomforest', '{"attendance_factor": "+0.12", "internal_marks_factor": "+0.22", "midterm_factor": "+0.20", "trend": "Stable"}'),
(3, 3,  95.80, 'A+', 'LOW_RISK',    0.98, 'v1.0-randomforest', '{"attendance_factor": "+0.20", "internal_marks_factor": "+0.35", "midterm_factor": "+0.28", "trend": "Strong Positive"}'),
(4, 4,  44.50, 'D',  'HIGH_RISK',   0.89, 'v1.0-randomforest', '{"attendance_factor": "-0.38", "internal_marks_factor": "-0.30", "midterm_factor": "-0.24", "trend": "Negative"}'),
(5, 16, 54.00, 'C',  'MEDIUM_RISK', 0.84, 'v1.0-randomforest', '{"attendance_factor": "-0.15", "internal_marks_factor": "-0.12", "midterm_factor": "+0.05", "trend": "Inconsistent"}'),
(6, 24, 56.50, 'C',  'MEDIUM_RISK', 0.82, 'v1.0-randomforest', '{"attendance_factor": "-0.10", "internal_marks_factor": "-0.14", "midterm_factor": "+0.02", "trend": "Needs Focus"}');

-- -----------------------------------------------------------------------------
-- 11. INSERT AI RECOMMENDATIONS
-- -----------------------------------------------------------------------------
INSERT INTO recommendations (recommendation_id, student_id, prediction_id, recommendation_text, recommendation_type, priority) VALUES
(1, 1, 1, 'Outstanding performance! Maintain your high attendance and continue practicing advanced AI and Data Structures algorithms.', 'POSITIVE_REINFORCEMENT', 'LOW'),
(2, 1, 1, 'Consider participating in competitive programming or research projects to leverage your strong academic foundation.', 'GENERAL_STUDY', 'LOW'),
(3, 2, 2, 'Good consistency across all subjects. Focus slightly more on Operating Systems to push your overall GPA above 9.0.', 'SUBJECT_FOCUS', 'MEDIUM'),
(4, 4, 4, 'CRITICAL: Your attendance (58.4%) is significantly lowering your internal assessment scores. Attend all upcoming lectures to meet eligibility.', 'ATTENDANCE', 'HIGH'),
(5, 4, 4, 'You are currently failing Database Management Systems (38/100) and Operating Systems (35/100). Schedule remedial tutoring sessions immediately.', 'SUBJECT_FOCUS', 'HIGH'),
(6, 4, 4, 'Complete pending assignment submissions and practice midterm exam papers for at least 45 minutes daily.', 'INTERNAL_MARKS', 'HIGH'),
(7, 16, 5, 'Improve your attendance in Computer Networks to boost internal scores from 12/20 to 16/20.', 'ATTENDANCE', 'MEDIUM'),
(8, 24, 6, 'Focus on core programming lab exercises to improve practical marks in Data Structures.', 'PRACTICAL', 'MEDIUM');
