package com.college.gradingsystem.service;

import com.college.gradingsystem.dto.MarkRequestDTO;
import com.college.gradingsystem.dto.MarkResponseDTO;
import com.college.gradingsystem.entity.*;
import com.college.gradingsystem.exception.ResourceNotFoundException;
import com.college.gradingsystem.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MarkService {

    private static final Logger log = LoggerFactory.getLogger(MarkService.class);

    private final MarkRepository markRepository;
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final TeacherRepository teacherRepository;
    private final PerformanceRepository performanceRepository;
    private final GradeCalculationService gradeCalculationService;
    private final MLService mlService;

    public MarkService(MarkRepository markRepository, StudentRepository studentRepository,
                       SubjectRepository subjectRepository, TeacherRepository teacherRepository,
                       PerformanceRepository performanceRepository, GradeCalculationService gradeCalculationService,
                       MLService mlService) {
        this.markRepository = markRepository;
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
        this.teacherRepository = teacherRepository;
        this.performanceRepository = performanceRepository;
        this.gradeCalculationService = gradeCalculationService;
        this.mlService = mlService;
    }

    @Transactional
    public MarkResponseDTO saveOrUpdateMark(MarkRequestDTO dto, Long userId) {
        Student student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + dto.getStudentId()));

        Subject subject = subjectRepository.findById(dto.getSubjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + dto.getSubjectId()));

        Teacher teacher = null;
        if (userId != null) {
            teacher = teacherRepository.findByUserId(userId).orElse(null);
        }

        Mark mark = markRepository.findByStudentIdAndSubjectId(student.getId(), subject.getId())
                .orElse(Mark.builder()
                        .student(student)
                        .subject(subject)
                        .build());

        mark.setInternalMarks(dto.getInternalMarks() != null ? dto.getInternalMarks() : BigDecimal.ZERO);
        mark.setAssignmentMarks(dto.getAssignmentMarks() != null ? dto.getAssignmentMarks() : BigDecimal.ZERO);
        mark.setPracticalMarks(dto.getPracticalMarks() != null ? dto.getPracticalMarks() : BigDecimal.ZERO);
        mark.setMidtermMarks(dto.getMidtermMarks() != null ? dto.getMidtermMarks() : BigDecimal.ZERO);
        mark.setFinalExamMarks(dto.getFinalExamMarks() != null ? dto.getFinalExamMarks() : BigDecimal.ZERO);

        BigDecimal totalMarks = gradeCalculationService.calculateTotalMarks(
                mark.getInternalMarks(), mark.getAssignmentMarks(),
                mark.getPracticalMarks(), mark.getMidtermMarks(), mark.getFinalExamMarks()
        );
        mark.setTotalMarks(totalMarks);

        BigDecimal percentage = gradeCalculationService.calculatePercentage(totalMarks, BigDecimal.valueOf(100.0));
        mark.setPercentage(percentage);

        GradeCalculationService.GradeResult gradeResult = gradeCalculationService.determineGrade(percentage);
        mark.setGrade(gradeResult.getGrade());
        mark.setGradePoint(gradeResult.getGradePoint());
        mark.setIsPassed(gradeResult.isPassed());

        if (teacher != null) {
            mark.setEvaluatedBy(teacher);
        }
        mark.setEvaluatedAt(LocalDateTime.now());

        Mark savedMark = markRepository.save(mark);

        updateStudentPerformance(student);

        try {
            mlService.predictAndSaveForStudent(student.getId());
        } catch (Exception e) {
            log.warn("Could not synchronize ML prediction for student {}: {}", student.getId(), e.getMessage());
        }

        return mapToDTO(savedMark);
    }

    @Transactional
    public void updateStudentPerformance(Student student) {
        List<Mark> studentMarks = markRepository.findByStudentId(student.getId());
        if (studentMarks.isEmpty()) return;

        BigDecimal sumMarks = BigDecimal.ZERO;
        BigDecimal sumMax = BigDecimal.ZERO;
        int passed = 0;
        int failed = 0;

        List<BigDecimal> gradePoints = new ArrayList<>();
        List<Integer> credits = new ArrayList<>();

        for (Mark m : studentMarks) {
            sumMarks = sumMarks.add(m.getTotalMarks() != null ? m.getTotalMarks() : BigDecimal.ZERO);
            sumMax = sumMax.add(BigDecimal.valueOf(100.0));
            gradePoints.add(m.getGradePoint() != null ? m.getGradePoint() : BigDecimal.ZERO);
            credits.add(m.getSubject().getCredits() != null ? m.getSubject().getCredits() : 3);

            if (Boolean.TRUE.equals(m.getIsPassed())) {
                passed++;
            } else {
                failed++;
            }
        }

        BigDecimal percentage = sumMax.compareTo(BigDecimal.ZERO) > 0
                ? sumMarks.multiply(BigDecimal.valueOf(100.0)).divide(sumMax, 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        BigDecimal gpa = gradeCalculationService.calculateGPA(gradePoints, credits);

        Performance.PerformanceStatus status;
        if (gpa.compareTo(BigDecimal.valueOf(9.0)) >= 0) status = Performance.PerformanceStatus.OUTSTANDING;
        else if (gpa.compareTo(BigDecimal.valueOf(8.0)) >= 0) status = Performance.PerformanceStatus.EXCELLENT;
        else if (gpa.compareTo(BigDecimal.valueOf(7.0)) >= 0) status = Performance.PerformanceStatus.GOOD;
        else if (gpa.compareTo(BigDecimal.valueOf(5.5)) >= 0) status = Performance.PerformanceStatus.AVERAGE;
        else if (gpa.compareTo(BigDecimal.valueOf(4.0)) >= 0) status = Performance.PerformanceStatus.NEEDS_IMPROVEMENT;
        else status = Performance.PerformanceStatus.AT_RISK;

        Performance performance = performanceRepository.findByStudentIdAndSemester(student.getId(), student.getSemester())
                .orElse(Performance.builder()
                        .student(student)
                        .semester(student.getSemester())
                        .build());

        performance.setTotalMarks(sumMarks);
        performance.setMaxMarks(sumMax);
        performance.setPercentage(percentage);
        performance.setGpa(gpa);
        performance.setPassedSubjects(passed);
        performance.setFailedSubjects(failed);
        performance.setPerformanceStatus(status);
        performance.setLastCalculated(LocalDateTime.now());

        performanceRepository.save(performance);
    }

    public List<MarkResponseDTO> getMarksByStudent(Long studentId) {
        return markRepository.findByStudentId(studentId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<MarkResponseDTO> getMarksBySubject(Long subjectId) {
        return markRepository.findBySubjectId(subjectId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteMark(Long markId) {
        Mark mark = markRepository.findById(markId)
                .orElseThrow(() -> new ResourceNotFoundException("Mark record not found with ID: " + markId));
        Student student = mark.getStudent();
        markRepository.delete(mark);
        updateStudentPerformance(student);
    }

    public MarkResponseDTO mapToDTO(Mark mark) {
        return MarkResponseDTO.builder()
                .id(mark.getId())
                .studentId(mark.getStudent().getId())
                .studentName(mark.getStudent().getName())
                .rollNumber(mark.getStudent().getRollNumber())
                .subjectId(mark.getSubject().getId())
                .subjectCode(mark.getSubject().getSubjectCode())
                .subjectName(mark.getSubject().getSubjectName())
                .credits(mark.getSubject().getCredits())
                .internalMarks(mark.getInternalMarks())
                .assignmentMarks(mark.getAssignmentMarks())
                .practicalMarks(mark.getPracticalMarks())
                .midtermMarks(mark.getMidtermMarks())
                .finalExamMarks(mark.getFinalExamMarks())
                .totalMarks(mark.getTotalMarks())
                .percentage(mark.getPercentage())
                .grade(mark.getGrade())
                .gradePoint(mark.getGradePoint())
                .isPassed(mark.getIsPassed())
                .evaluatedBy(mark.getEvaluatedBy() != null ? mark.getEvaluatedBy().getId() : null)
                .evaluatorName(mark.getEvaluatedBy() != null ? mark.getEvaluatedBy().getName() : "Faculty")
                .evaluatedAt(mark.getEvaluatedAt())
                .build();
    }
}
