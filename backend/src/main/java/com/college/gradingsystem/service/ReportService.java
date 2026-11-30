package com.college.gradingsystem.service;

import com.college.gradingsystem.dto.*;
import com.college.gradingsystem.entity.*;
import com.college.gradingsystem.repository.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ReportService {

    private final StudentService studentService;
    private final MarkService markService;
    private final AttendanceService attendanceService;
    private final PerformanceRepository performanceRepository;
    private final PredictionRepository predictionRepository;
    private final RecommendationService recommendationService;

    public ReportService(StudentService studentService, MarkService markService,
                         AttendanceService attendanceService, PerformanceRepository performanceRepository,
                         PredictionRepository predictionRepository, RecommendationService recommendationService) {
        this.studentService = studentService;
        this.markService = markService;
        this.attendanceService = attendanceService;
        this.performanceRepository = performanceRepository;
        this.predictionRepository = predictionRepository;
        this.recommendationService = recommendationService;
    }

    public ReportDTO generateStudentTranscript(Long studentId, Integer semester) {
        StudentDTO student = studentService.getStudentById(studentId);
        if (semester == null) semester = student.getSemester();

        List<MarkResponseDTO> marks = markService.getMarksByStudent(studentId);
        List<AttendanceDTO> attendance = attendanceService.getAttendanceByStudent(studentId);
        List<RecommendationDTO> recommendations = recommendationService.getRecommendationsByStudent(studentId);

        Optional<Performance> perfOpt = performanceRepository.findByStudentIdAndSemester(studentId, semester);
        PerformanceDTO performance = perfOpt.map(p -> PerformanceDTO.builder()
                .id(p.getId())
                .studentId(studentId)
                .semester(p.getSemester())
                .totalMarks(p.getTotalMarks())
                .maxMarks(p.getMaxMarks())
                .percentage(p.getPercentage())
                .gpa(p.getGpa())
                .passedSubjects(p.getPassedSubjects())
                .failedSubjects(p.getFailedSubjects())
                .classRank(p.getClassRank())
                .performanceStatus(p.getPerformanceStatus())
                .build()).orElse(null);

        Optional<Prediction> predOpt = predictionRepository.findTopByStudentIdOrderByPredictionDateDesc(studentId);
        MLPredictionResponseDTO.PredictionDetail predictionDetail = predOpt.map(pr -> MLPredictionResponseDTO.PredictionDetail.builder()
                .predictedScore(pr.getPredictedScore())
                .predictedGrade(pr.getPredictedGrade())
                .riskLevel(pr.getRiskLevel().name())
                .confidenceScore(pr.getConfidenceScore())
                .modelVersion(pr.getModelVersion())
                .build()).orElse(null);

        BigDecimal gpa = performance != null ? performance.getGpa() : BigDecimal.ZERO;
        String verdict;
        if (gpa.compareTo(BigDecimal.valueOf(8.5)) >= 0) {
            verdict = "PASSED WITH DISTINCTION";
        } else if (gpa.compareTo(BigDecimal.valueOf(6.5)) >= 0) {
            verdict = "PASSED FIRST CLASS";
        } else if (gpa.compareTo(BigDecimal.valueOf(5.0)) >= 0) {
            verdict = "PASSED SECOND CLASS";
        } else {
            verdict = "ACADEMIC PROBATION / BACKLOGS DETECTED";
        }

        return ReportDTO.builder()
                .reportTitle("OFFICIAL SEMESTER GRADE REPORT & ACADEMIC TRANSCRIPT")
                .institutionName("DEPARTMENT OF COMPUTER SCIENCE & ENGINEERING")
                .academicYear("2026-2027")
                .semester(semester)
                .generatedAt(LocalDateTime.now())
                .generatedBy("Automated Grading & Prediction Engine")
                .student(student)
                .performance(performance)
                .marks(marks)
                .attendanceList(attendance)
                .prediction(predictionDetail)
                .recommendations(recommendations)
                .semesterGpa(gpa)
                .cumulativePercentage(performance != null ? performance.getPercentage() : BigDecimal.ZERO)
                .finalVerdict(verdict)
                .build();
    }
}
