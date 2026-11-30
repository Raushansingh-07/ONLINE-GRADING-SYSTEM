package com.college.gradingsystem.service;

import com.college.gradingsystem.dto.AnalyticsSummaryDTO;
import com.college.gradingsystem.dto.StudentDTO;
import com.college.gradingsystem.entity.Mark;
import com.college.gradingsystem.entity.Prediction;
import com.college.gradingsystem.entity.Subject;
import com.college.gradingsystem.repository.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final SubjectRepository subjectRepository;
    private final MarkRepository markRepository;
    private final PerformanceRepository performanceRepository;
    private final PredictionRepository predictionRepository;
    private final StudentService studentService;

    public AnalyticsService(StudentRepository studentRepository, TeacherRepository teacherRepository,
                            SubjectRepository subjectRepository, MarkRepository markRepository,
                            PerformanceRepository performanceRepository, PredictionRepository predictionRepository,
                            StudentService studentService) {
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.subjectRepository = subjectRepository;
        this.markRepository = markRepository;
        this.performanceRepository = performanceRepository;
        this.predictionRepository = predictionRepository;
        this.studentService = studentService;
    }

    public AnalyticsSummaryDTO getSystemAnalytics() {
        long totalStudents = studentRepository.count();
        long totalTeachers = teacherRepository.count();
        long totalSubjects = subjectRepository.count();

        Double avgGpaVal = performanceRepository.getOverallAverageGpa();
        BigDecimal avgGpa = avgGpaVal != null ? BigDecimal.valueOf(avgGpaVal).setScale(2, RoundingMode.HALF_UP) : BigDecimal.valueOf(7.5);

        Double avgPctVal = performanceRepository.getOverallAveragePercentage();
        BigDecimal avgPct = avgPctVal != null ? BigDecimal.valueOf(avgPctVal).setScale(2, RoundingMode.HALF_UP) : BigDecimal.valueOf(75.0);

        long passedMarks = markRepository.countPassedMarks();
        long failedMarks = markRepository.countFailedMarks();
        long totalMarksRecords = passedMarks + failedMarks;

        double passRate = totalMarksRecords > 0 ? ((double) passedMarks / totalMarksRecords) * 100.0 : 88.0;
        double failRate = totalMarksRecords > 0 ? ((double) failedMarks / totalMarksRecords) * 100.0 : 12.0;

        long highRisk = predictionRepository.countByRiskLevel(Prediction.RiskLevel.HIGH_RISK);
        long medRisk = predictionRepository.countByRiskLevel(Prediction.RiskLevel.MEDIUM_RISK);
        long lowRisk = predictionRepository.countByRiskLevel(Prediction.RiskLevel.LOW_RISK);

        Map<String, Long> gradeDist = new LinkedHashMap<>();
        gradeDist.put("A+", 0L);
        gradeDist.put("A", 0L);
        gradeDist.put("B+", 0L);
        gradeDist.put("B", 0L);
        gradeDist.put("C", 0L);
        gradeDist.put("D", 0L);
        gradeDist.put("F", 0L);

        List<Mark> allMarks = markRepository.findAll();
        for (Mark m : allMarks) {
            String g = m.getGrade();
            if (g != null) {
                gradeDist.put(g, gradeDist.getOrDefault(g, 0L) + 1);
            }
        }

        Map<String, Double> subjectPassRates = new LinkedHashMap<>();
        List<Subject> subjects = subjectRepository.findAll();
        for (Subject sub : subjects) {
            List<Mark> subMarks = markRepository.findBySubjectId(sub.getId());
            if (!subMarks.isEmpty()) {
                long subPassed = subMarks.stream().filter(m -> Boolean.TRUE.equals(m.getIsPassed())).count();
                double pct = ((double) subPassed / subMarks.size()) * 100.0;
                subjectPassRates.put(sub.getSubjectCode() + " - " + sub.getSubjectName(), Math.round(pct * 10.0) / 10.0);
            }
        }

        List<StudentDTO> allStudents = studentService.getAllStudents();
        List<StudentDTO> topStudents = allStudents.stream()
                .filter(s -> s.getCurrentGpa() != null)
                .sorted(Comparator.comparing(StudentDTO::getCurrentGpa).reversed())
                .limit(5)
                .collect(Collectors.toList());

        List<StudentDTO> highRiskStudents = allStudents.stream()
                .filter(s -> "HIGH_RISK".equals(s.getRiskLevel()) || (s.getCurrentGpa() != null && s.getCurrentGpa().compareTo(BigDecimal.valueOf(5.0)) < 0))
                .collect(Collectors.toList());

        return AnalyticsSummaryDTO.builder()
                .totalStudents(totalStudents)
                .totalTeachers(totalTeachers)
                .totalSubjects(totalSubjects)
                .averageGpa(avgGpa)
                .averagePercentage(avgPct)
                .passPercentage(Math.round(passRate * 10.0) / 10.0)
                .failPercentage(Math.round(failRate * 10.0) / 10.0)
                .highRiskCount(highRisk)
                .mediumRiskCount(medRisk)
                .lowRiskCount(lowRisk)
                .gradeDistribution(gradeDist)
                .subjectWisePassRates(subjectPassRates)
                .topPerformingStudents(topStudents)
                .highRiskStudents(highRiskStudents)
                .build();
    }
}
