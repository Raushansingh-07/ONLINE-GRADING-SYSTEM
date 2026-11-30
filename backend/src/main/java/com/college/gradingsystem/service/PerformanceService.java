package com.college.gradingsystem.service;

import com.college.gradingsystem.dto.MarkResponseDTO;
import com.college.gradingsystem.dto.PerformanceDTO;
import com.college.gradingsystem.entity.Performance;
import com.college.gradingsystem.entity.Student;
import com.college.gradingsystem.exception.ResourceNotFoundException;
import com.college.gradingsystem.repository.MarkRepository;
import com.college.gradingsystem.repository.PerformanceRepository;
import com.college.gradingsystem.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PerformanceService {

    private final PerformanceRepository performanceRepository;
    private final StudentRepository studentRepository;
    private final MarkRepository markRepository;
    private final MarkService markService;

    public PerformanceService(PerformanceRepository performanceRepository, StudentRepository studentRepository,
                              MarkRepository markRepository, MarkService markService) {
        this.performanceRepository = performanceRepository;
        this.studentRepository = studentRepository;
        this.markRepository = markRepository;
        this.markService = markService;
    }

    public PerformanceDTO getPerformanceByStudentAndSemester(Long studentId, Integer semester) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        final int targetSemester = (semester != null) ? semester : student.getSemester();

        Performance performance = performanceRepository.findByStudentIdAndSemester(studentId, targetSemester)
                .orElseThrow(() -> new ResourceNotFoundException("Performance record not found for student " + studentId + " semester " + targetSemester));

        return mapToDTO(performance);
    }

    public List<PerformanceDTO> getAllPerformanceByStudent(Long studentId) {
        return performanceRepository.findByStudentId(studentId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<PerformanceDTO> getLeaderboard(Integer semester) {
        if (semester == null) semester = 3;
        return performanceRepository.findBySemesterOrderByGpaDesc(semester).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public PerformanceDTO mapToDTO(Performance performance) {
        List<MarkResponseDTO> marks = markRepository.findByStudentId(performance.getStudent().getId()).stream()
                .map(markService::mapToDTO)
                .collect(Collectors.toList());

        return PerformanceDTO.builder()
                .id(performance.getId())
                .studentId(performance.getStudent().getId())
                .studentName(performance.getStudent().getName())
                .rollNumber(performance.getStudent().getRollNumber())
                .department(performance.getStudent().getDepartment())
                .semester(performance.getSemester())
                .totalMarks(performance.getTotalMarks())
                .maxMarks(performance.getMaxMarks())
                .percentage(performance.getPercentage())
                .gpa(performance.getGpa())
                .passedSubjects(performance.getPassedSubjects())
                .failedSubjects(performance.getFailedSubjects())
                .classRank(performance.getClassRank())
                .performanceStatus(performance.getPerformanceStatus())
                .lastCalculated(performance.getLastCalculated())
                .marks(marks)
                .build();
    }
}
