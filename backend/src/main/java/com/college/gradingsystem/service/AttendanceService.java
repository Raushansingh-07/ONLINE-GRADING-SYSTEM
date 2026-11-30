package com.college.gradingsystem.service;

import com.college.gradingsystem.dto.AttendanceDTO;
import com.college.gradingsystem.entity.Attendance;
import com.college.gradingsystem.entity.Student;
import com.college.gradingsystem.entity.Subject;
import com.college.gradingsystem.exception.BadRequestException;
import com.college.gradingsystem.exception.ResourceNotFoundException;
import com.college.gradingsystem.repository.AttendanceRepository;
import com.college.gradingsystem.repository.StudentRepository;
import com.college.gradingsystem.repository.SubjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final MLService mlService;

    public AttendanceService(AttendanceRepository attendanceRepository, StudentRepository studentRepository,
                             SubjectRepository subjectRepository, MLService mlService) {
        this.attendanceRepository = attendanceRepository;
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
        this.mlService = mlService;
    }

    public List<AttendanceDTO> getAttendanceByStudent(Long studentId) {
        return attendanceRepository.findByStudentId(studentId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<AttendanceDTO> getAttendanceBySubject(Long subjectId) {
        return attendanceRepository.findBySubjectId(subjectId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public AttendanceDTO recordAttendance(AttendanceDTO dto) {
        Student student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + dto.getStudentId()));

        Subject subject = subjectRepository.findById(dto.getSubjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + dto.getSubjectId()));

        if (dto.getAttendedClasses() > dto.getTotalClasses()) {
            throw new BadRequestException("Attended classes cannot exceed total classes");
        }

        Attendance attendance = attendanceRepository.findByStudentIdAndSubjectId(student.getId(), subject.getId())
                .orElse(Attendance.builder()
                        .student(student)
                        .subject(subject)
                        .build());

        attendance.setTotalClasses(dto.getTotalClasses());
        attendance.setAttendedClasses(dto.getAttendedClasses());

        BigDecimal percentage = BigDecimal.ZERO;
        if (dto.getTotalClasses() > 0) {
            percentage = BigDecimal.valueOf(dto.getAttendedClasses())
                    .multiply(BigDecimal.valueOf(100.0))
                    .divide(BigDecimal.valueOf(dto.getTotalClasses()), 2, RoundingMode.HALF_UP);
        }
        attendance.setAttendancePercentage(percentage);
        attendance.setLastUpdated(LocalDateTime.now());

        Attendance saved = attendanceRepository.save(attendance);

        try {
            mlService.predictAndSaveForStudent(student.getId());
        } catch (Exception ignored) {}

        return mapToDTO(saved);
    }

    public AttendanceDTO mapToDTO(Attendance attendance) {
        return AttendanceDTO.builder()
                .id(attendance.getId())
                .studentId(attendance.getStudent().getId())
                .studentName(attendance.getStudent().getName())
                .rollNumber(attendance.getStudent().getRollNumber())
                .subjectId(attendance.getSubject().getId())
                .subjectCode(attendance.getSubject().getSubjectCode())
                .subjectName(attendance.getSubject().getSubjectName())
                .totalClasses(attendance.getTotalClasses())
                .attendedClasses(attendance.getAttendedClasses())
                .attendancePercentage(attendance.getAttendancePercentage())
                .lastUpdated(attendance.getLastUpdated())
                .build();
    }
}
