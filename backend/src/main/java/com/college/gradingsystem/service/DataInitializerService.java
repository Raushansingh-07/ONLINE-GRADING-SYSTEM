package com.college.gradingsystem.service;

import com.college.gradingsystem.entity.*;
import com.college.gradingsystem.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataInitializerService implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializerService.class);

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final SubjectRepository subjectRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final MarkRepository markRepository;
    private final AttendanceRepository attendanceRepository;
    private final PerformanceRepository performanceRepository;
    private final PredictionRepository predictionRepository;
    private final RecommendationRepository recommendationRepository;
    private final AcademicYearRepository academicYearRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializerService(UserRepository userRepository, StudentRepository studentRepository,
                                  TeacherRepository teacherRepository, SubjectRepository subjectRepository,
                                  EnrollmentRepository enrollmentRepository, MarkRepository markRepository,
                                  AttendanceRepository attendanceRepository, PerformanceRepository performanceRepository,
                                  PredictionRepository predictionRepository, RecommendationRepository recommendationRepository,
                                  AcademicYearRepository academicYearRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.subjectRepository = subjectRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.markRepository = markRepository;
        this.attendanceRepository = attendanceRepository;
        this.performanceRepository = performanceRepository;
        this.predictionRepository = predictionRepository;
        this.recommendationRepository = recommendationRepository;
        this.academicYearRepository = academicYearRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (userRepository.count() > 0) {
            log.info("Database already initialized with {} users. Skipping seed.", userRepository.count());
            return;
        }

        log.info("Initializing comprehensive seed data for Automated Student Grading System...");

        // 1. Academic Years
        academicYearRepository.save(AcademicYear.builder().yearCode("2025-2026-SEM1").semester(1).status(AcademicYear.AcademicStatus.COMPLETED).startDate(LocalDate.of(2025, 8, 1)).endDate(LocalDate.of(2025, 12, 15)).build());
        academicYearRepository.save(AcademicYear.builder().yearCode("2025-2026-SEM2").semester(2).status(AcademicYear.AcademicStatus.COMPLETED).startDate(LocalDate.of(2026, 1, 5)).endDate(LocalDate.of(2026, 5, 20)).build());
        academicYearRepository.save(AcademicYear.builder().yearCode("2026-2027-SEM3").semester(3).status(AcademicYear.AcademicStatus.ACTIVE).startDate(LocalDate.of(2026, 8, 1)).endDate(LocalDate.of(2026, 12, 15)).build());

        // 2. Admin User
        userRepository.save(User.builder()
                .username("admin")
                .email("admin@example.com")
                .fullName("System Administrator")
                .password(passwordEncoder.encode("admin123"))
                .role(Role.ADMIN)
                .isActive(true)
                .build());

        // 3. Teachers (6 Faculty Members)
        String[] teacherNames = {
                "Dr. Ramesh Sharma", "Prof. Ananya Iyer", "Dr. Vikram Singh",
                "Prof. Priya Nair", "Dr. Arun Patel", "Prof. Kavita Deshmukh"
        };
        String[] teacherEmails = {
                "teacher@example.com", "ananya.iyer@example.com", "vikram.singh@example.com",
                "priya.nair@example.com", "arun.patel@example.com", "kavita.deshmukh@example.com"
        };
        String[] teacherUsernames = {"teacher", "prof_ananya", "dr_vikram", "prof_priya", "dr_arun", "prof_kavita"};
        String[] teacherCodes = {"EMP-CS-101", "EMP-CS-102", "EMP-CS-103", "EMP-CS-104", "EMP-CS-105", "EMP-CS-106"};

        List<Teacher> teachers = new ArrayList<>();
        for (int i = 0; i < teacherNames.length; i++) {
            User u = userRepository.save(User.builder()
                    .username(teacherUsernames[i])
                    .email(teacherEmails[i])
                    .fullName(teacherNames[i])
                    .password(passwordEncoder.encode("teacher123"))
                    .role(Role.TEACHER)
                    .isActive(true)
                    .build());

            Teacher t = teacherRepository.save(Teacher.builder()
                    .user(u)
                    .employeeCode(teacherCodes[i])
                    .name(teacherNames[i])
                    .email(teacherEmails[i])
                    .phone("+91 98765 4321" + i)
                    .department("Computer Science")
                    .designation(i == 0 ? "Professor & HOD" : (i % 2 == 0 ? "Associate Professor" : "Assistant Professor"))
                    .build());
            teachers.add(t);
        }

        // 4. Subjects (8 Core Academic Courses)
        String[] subCodes = {"CS301", "CS302", "CS303", "CS304", "CS305", "CS306", "IT301", "CS307"};
        String[] subNames = {
                "Database Management Systems", "Data Structures & Algorithms", "Operating Systems",
                "Artificial Intelligence & ML", "Computer Networks", "Discrete Mathematics",
                "Web Application Development", "Software Engineering"
        };
        int[] subCredits = {4, 4, 3, 4, 3, 3, 3, 3};

        List<Subject> subjects = new ArrayList<>();
        for (int i = 0; i < subCodes.length; i++) {
            Subject s = subjectRepository.save(Subject.builder()
                    .subjectCode(subCodes[i])
                    .subjectName(subNames[i])
                    .credits(subCredits[i])
                    .semester(3)
                    .department(i == 6 ? "Information Technology" : "Computer Science")
                    .teacher(teachers.get(i % teachers.size()))
                    .maxInternalMarks(BigDecimal.valueOf(20.0))
                    .maxAssignmentMarks(BigDecimal.valueOf(10.0))
                    .maxPracticalMarks(BigDecimal.valueOf(20.0))
                    .maxMidtermMarks(BigDecimal.valueOf(20.0))
                    .maxFinalExamMarks(BigDecimal.valueOf(30.0))
                    .build());
            subjects.add(s);
        }

        // 5. Students (25 Students)
        String[] studentNames = {
                "Aarav Mehta", "Rohan Kumar", "Sneha Patil", "Rahul Verma", "Diya Sen",
                "Kunal Joshi", "Ananya Mukherjee", "Aditya Bose", "Ishita Reddy", "Tanmay Gupta",
                "Meera Chatterjee", "Siddharth Mishra", "Pooja Hegde", "Varun Dhar", "Neha Kulkarni",
                "Manish Saxena", "Riya Chopra", "Ayush Thakur", "Shreya Ghosal", "Kartik Nambiar",
                "Tanya Bhatia", "Harsh Pandey", "Kritika Sharma", "Gaurav Jain", "Swati Malhotra"
        };

        List<Student> students = new ArrayList<>();
        for (int i = 0; i < studentNames.length; i++) {
            String roll = String.format("CS2024-%03d", i + 1);
            String email = (i == 0) ? "student@example.com" : studentNames[i].toLowerCase().replace(" ", ".") + "@example.com";
            String username = (i == 0) ? "student" : studentNames[i].toLowerCase().replace(" ", "_");

            User u = userRepository.save(User.builder()
                    .username(username)
                    .email(email)
                    .fullName(studentNames[i])
                    .password(passwordEncoder.encode("student123"))
                    .role(Role.STUDENT)
                    .isActive(true)
                    .build());

            Student st = studentRepository.save(Student.builder()
                    .user(u)
                    .rollNumber(roll)
                    .name(studentNames[i])
                    .email(email)
                    .phone(String.format("+91 91234 567%02d", i))
                    .department(i % 4 == 0 ? "Information Technology" : "Computer Science")
                    .semester(3)
                    .section(i % 2 == 0 ? "A" : "B")
                    .dateOfBirth(LocalDate.of(2004, (i % 12) + 1, (i % 25) + 1))
                    .build());
            students.add(st);

            // Enroll in core subjects 1 to 6
            for (int subIdx = 0; subIdx < 6; subIdx++) {
                enrollmentRepository.save(Enrollment.builder()
                        .student(st)
                        .subject(subjects.get(subIdx))
                        .semester(3)
                        .academicYear("2026-2027")
                        .status(Enrollment.EnrollmentStatus.ENROLLED)
                        .build());
            }
        }

        // 6. Generate Marks & Attendance
        for (int sIdx = 0; sIdx < students.size(); sIdx++) {
            Student st = students.get(sIdx);
            BigDecimal sumTotal = BigDecimal.ZERO;
            BigDecimal sumMax = BigDecimal.ZERO;
            int passedCount = 0;
            int failedCount = 0;
            List<BigDecimal> gps = new ArrayList<>();
            List<Integer> creds = new ArrayList<>();

            for (int subIdx = 0; subIdx < 6; subIdx++) {
                Subject sub = subjects.get(subIdx);

                double internal, assignment, practical, midterm, finalExam;

                if (sIdx == 0) { // Aarav Mehta: Top performer (~93%)
                    internal = 19.0; assignment = 9.5; practical = 19.0; midterm = 18.5; finalExam = 28.0;
                } else if (sIdx == 1) { // Rohan Kumar: Good performer (~82%)
                    internal = 16.5; assignment = 8.0; practical = 16.5; midterm = 16.0; finalExam = 25.0;
                } else if (sIdx == 2) { // Sneha Patil: Outstanding (~95%)
                    internal = 19.5; assignment = 9.8; practical = 19.5; midterm = 19.0; finalExam = 29.0;
                } else if (sIdx == 3) { // Rahul Verma: High Risk (~41%)
                    if (subIdx == 0 || subIdx == 2) {
                        internal = 8.0; assignment = 3.5; practical = 9.0; midterm = 7.5; finalExam = 10.0;
                    } else {
                        internal = 9.5; assignment = 4.5; practical = 10.0; midterm = 8.5; finalExam = 13.5;
                    }
                } else {
                    double base = 12.0 + ((sIdx * 3 + subIdx) % 7);
                    internal = base;
                    assignment = 6.0 + ((sIdx * 2 + subIdx) % 4);
                    practical = 13.0 + ((sIdx * 4 + subIdx) % 7);
                    midterm = 12.0 + ((sIdx * 5 + subIdx) % 8);
                    finalExam = 18.0 + ((sIdx * 7 + subIdx) % 12);
                }

                double tot = internal + assignment + practical + midterm + finalExam;
                tot = Math.min(99.0, Math.max(20.0, tot));
                double pct = tot;

                String grade;
                double gp;
                boolean isPassed;

                if (tot >= 90.0) { grade = "A+"; gp = 10.0; isPassed = true; }
                else if (tot >= 80.0) { grade = "A"; gp = 9.0; isPassed = true; }
                else if (tot >= 70.0) { grade = "B+"; gp = 8.0; isPassed = true; }
                else if (tot >= 60.0) { grade = "B"; gp = 7.0; isPassed = true; }
                else if (tot >= 50.0) { grade = "C"; gp = 6.0; isPassed = true; }
                else if (tot >= 40.0) { grade = "D"; gp = 5.0; isPassed = true; }
                else { grade = "F"; gp = 0.0; isPassed = false; }

                if (isPassed) passedCount++; else failedCount++;

                markRepository.save(Mark.builder()
                        .student(st)
                        .subject(sub)
                        .internalMarks(BigDecimal.valueOf(internal).setScale(2, RoundingMode.HALF_UP))
                        .assignmentMarks(BigDecimal.valueOf(assignment).setScale(2, RoundingMode.HALF_UP))
                        .practicalMarks(BigDecimal.valueOf(practical).setScale(2, RoundingMode.HALF_UP))
                        .midtermMarks(BigDecimal.valueOf(midterm).setScale(2, RoundingMode.HALF_UP))
                        .finalExamMarks(BigDecimal.valueOf(finalExam).setScale(2, RoundingMode.HALF_UP))
                        .totalMarks(BigDecimal.valueOf(tot).setScale(2, RoundingMode.HALF_UP))
                        .percentage(BigDecimal.valueOf(pct).setScale(2, RoundingMode.HALF_UP))
                        .grade(grade)
                        .gradePoint(BigDecimal.valueOf(gp).setScale(2, RoundingMode.HALF_UP))
                        .isPassed(isPassed)
                        .evaluatedBy(sub.getTeacher())
                        .evaluatedAt(LocalDateTime.now())
                        .build());

                sumTotal = sumTotal.add(BigDecimal.valueOf(tot));
                sumMax = sumMax.add(BigDecimal.valueOf(100.0));
                gps.add(BigDecimal.valueOf(gp));
                creds.add(sub.getCredits());

                // Attendance
                int totalClasses = 45;
                int attended;
                if (sIdx == 0 || sIdx == 2) attended = 43;
                else if (sIdx == 3) attended = 26;
                else attended = 32 + ((sIdx * 7 + subIdx) % 13);

                double attPct = ((double) attended / totalClasses) * 100.0;
                attendanceRepository.save(Attendance.builder()
                        .student(st)
                        .subject(sub)
                        .totalClasses(totalClasses)
                        .attendedClasses(attended)
                        .attendancePercentage(BigDecimal.valueOf(attPct).setScale(2, RoundingMode.HALF_UP))
                        .lastUpdated(LocalDateTime.now())
                        .build());
            }

            // Performance
            BigDecimal overallPct = sumTotal.divide(sumMax, 4, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100.0)).setScale(2, RoundingMode.HALF_UP);
            BigDecimal weightedPoints = BigDecimal.ZERO;
            int totalCredits = 0;
            for (int k = 0; k < gps.size(); k++) {
                weightedPoints = weightedPoints.add(gps.get(k).multiply(BigDecimal.valueOf(creds.get(k))));
                totalCredits += creds.get(k);
            }
            BigDecimal gpa = weightedPoints.divide(BigDecimal.valueOf(totalCredits), 2, RoundingMode.HALF_UP);

            Performance.PerformanceStatus perfStatus;
            if (gpa.compareTo(BigDecimal.valueOf(9.0)) >= 0) perfStatus = Performance.PerformanceStatus.OUTSTANDING;
            else if (gpa.compareTo(BigDecimal.valueOf(8.0)) >= 0) perfStatus = Performance.PerformanceStatus.EXCELLENT;
            else if (gpa.compareTo(BigDecimal.valueOf(7.0)) >= 0) perfStatus = Performance.PerformanceStatus.GOOD;
            else if (gpa.compareTo(BigDecimal.valueOf(5.5)) >= 0) perfStatus = Performance.PerformanceStatus.AVERAGE;
            else if (gpa.compareTo(BigDecimal.valueOf(4.0)) >= 0) perfStatus = Performance.PerformanceStatus.NEEDS_IMPROVEMENT;
            else perfStatus = Performance.PerformanceStatus.AT_RISK;

            performanceRepository.save(Performance.builder()
                    .student(st)
                    .semester(3)
                    .totalMarks(sumTotal.setScale(2, RoundingMode.HALF_UP))
                    .maxMarks(sumMax.setScale(2, RoundingMode.HALF_UP))
                    .percentage(overallPct)
                    .gpa(gpa)
                    .passedSubjects(passedCount)
                    .failedSubjects(failedCount)
                    .classRank(sIdx + 1)
                    .performanceStatus(perfStatus)
                    .lastCalculated(LocalDateTime.now())
                    .build());

            // Initial ML Prediction & Recommendations
            double predScore = (overallPct.doubleValue() * 0.85) + (sIdx == 3 ? -15.0 : (sIdx < 3 ? 5.0 : 0.0));
            predScore = Math.max(25.0, Math.min(98.0, predScore));
            String predGrade = predScore >= 90 ? "A+" : (predScore >= 80 ? "A" : (predScore >= 70 ? "B+" : (predScore >= 60 ? "B" : (predScore >= 50 ? "C" : (predScore >= 40 ? "D" : "F")))));
            Prediction.RiskLevel risk = (predScore < 50.0 || sIdx == 3) ? Prediction.RiskLevel.HIGH_RISK : (predScore < 70.0 ? Prediction.RiskLevel.MEDIUM_RISK : Prediction.RiskLevel.LOW_RISK);

            Prediction pred = predictionRepository.save(Prediction.builder()
                    .student(st)
                    .predictedScore(BigDecimal.valueOf(predScore).setScale(2, RoundingMode.HALF_UP))
                    .predictedGrade(predGrade)
                    .riskLevel(risk)
                    .confidenceScore(BigDecimal.valueOf(0.94))
                    .modelVersion("v1.0-randomforest")
                    .predictionFactors("{\"attendance_factor\": \"" + (sIdx == 3 ? "-0.38" : "+0.20") + "\", \"internal_assessment\": \"" + (sIdx == 3 ? "Below Benchmark" : "Consistent") + "\"}")
                    .predictionDate(LocalDateTime.now())
                    .build());

            if (sIdx == 3) {
                recommendationRepository.save(Recommendation.builder()
                        .student(st)
                        .prediction(pred)
                        .recommendationText("CRITICAL: Attendance (57.8%) is critically low. Attend all upcoming lectures to meet minimum eligibility.")
                        .recommendationType(Recommendation.RecommendationType.ATTENDANCE)
                        .priority(Recommendation.Priority.HIGH)
                        .isRead(false)
                        .build());
                recommendationRepository.save(Recommendation.builder()
                        .student(st)
                        .prediction(pred)
                        .recommendationText("Urgent remedial tutoring needed in Database Management Systems and Operating Systems.")
                        .recommendationType(Recommendation.RecommendationType.SUBJECT_FOCUS)
                        .priority(Recommendation.Priority.HIGH)
                        .isRead(false)
                        .build());
            } else if (sIdx == 0 || sIdx == 2) {
                recommendationRepository.save(Recommendation.builder()
                        .student(st)
                        .prediction(pred)
                        .recommendationText("Outstanding performance across all core modules! Maintain current study habits and consider honors research.")
                        .recommendationType(Recommendation.RecommendationType.POSITIVE_REINFORCEMENT)
                        .priority(Recommendation.Priority.LOW)
                        .isRead(false)
                        .build());
            } else {
                recommendationRepository.save(Recommendation.builder()
                        .student(st)
                        .prediction(pred)
                        .recommendationText("Solid consistent performance. Solving past 3 years' examination problem sets will push your score above 85%.")
                        .recommendationType(Recommendation.RecommendationType.SUBJECT_FOCUS)
                        .priority(Recommendation.Priority.MEDIUM)
                        .isRead(false)
                        .build());
            }
        }

        log.info("Database successfully seeded with 25 students, 6 teachers, 8 subjects, 150 marks records, and ML predictions!");
    }
}
