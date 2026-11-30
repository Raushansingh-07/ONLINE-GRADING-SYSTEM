package com.college.gradingsystem.service;

import com.college.gradingsystem.dto.StudentDTO;
import com.college.gradingsystem.entity.*;
import com.college.gradingsystem.exception.BadRequestException;
import com.college.gradingsystem.exception.ResourceNotFoundException;
import com.college.gradingsystem.repository.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final PerformanceRepository performanceRepository;
    private final AttendanceRepository attendanceRepository;
    private final PredictionRepository predictionRepository;
    private final PasswordEncoder passwordEncoder;

    public StudentService(StudentRepository studentRepository, UserRepository userRepository,
                          PerformanceRepository performanceRepository, AttendanceRepository attendanceRepository,
                          PredictionRepository predictionRepository, PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
        this.performanceRepository = performanceRepository;
        this.attendanceRepository = attendanceRepository;
        this.predictionRepository = predictionRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<StudentDTO> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(this::mapToDTOWithSummary)
                .collect(Collectors.toList());
    }

    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + id));
        return mapToDTOWithSummary(student);
    }

    public StudentDTO getStudentByUserId(Long userId) {
        Student student = studentRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Student profile not found for user ID: " + userId));
        return mapToDTOWithSummary(student);
    }

    public List<StudentDTO> searchStudents(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllStudents();
        }
        return studentRepository.searchStudents(query.trim()).stream()
                .map(this::mapToDTOWithSummary)
                .collect(Collectors.toList());
    }

    public List<StudentDTO> getStudentsBySemester(Integer semester) {
        return studentRepository.findBySemester(semester).stream()
                .map(this::mapToDTOWithSummary)
                .collect(Collectors.toList());
    }

    @Transactional
    public StudentDTO createStudent(StudentDTO dto) {
        if (studentRepository.findByRollNumber(dto.getRollNumber()).isPresent()) {
            throw new BadRequestException("Roll number already exists: " + dto.getRollNumber());
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new BadRequestException("Email already in use: " + dto.getEmail());
        }

        User user = User.builder()
                .username(dto.getRollNumber().toLowerCase().replace("-", "_"))
                .email(dto.getEmail())
                .fullName(dto.getName())
                .password(passwordEncoder.encode("student123"))
                .role(Role.STUDENT)
                .isActive(true)
                .build();
        User savedUser = userRepository.save(user);

        Student student = Student.builder()
                .user(savedUser)
                .rollNumber(dto.getRollNumber())
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .department(dto.getDepartment() != null ? dto.getDepartment() : "Computer Science")
                .semester(dto.getSemester() != null ? dto.getSemester() : 1)
                .section(dto.getSection() != null ? dto.getSection() : "A")
                .dateOfBirth(dto.getDateOfBirth())
                .address(dto.getAddress())
                .build();

        Student savedStudent = studentRepository.save(student);
        return mapToDTOWithSummary(savedStudent);
    }

    @Transactional
    public StudentDTO updateStudent(Long id, StudentDTO dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + id));

        student.setName(dto.getName());
        student.setPhone(dto.getPhone());
        student.setDepartment(dto.getDepartment());
        student.setSemester(dto.getSemester());
        student.setSection(dto.getSection());
        student.setDateOfBirth(dto.getDateOfBirth());
        student.setAddress(dto.getAddress());

        if (student.getUser() != null) {
            student.getUser().setFullName(dto.getName());
            userRepository.save(student.getUser());
        }

        Student saved = studentRepository.save(student);
        return mapToDTOWithSummary(saved);
    }

    @Transactional
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + id));
        User user = student.getUser();
        studentRepository.delete(student);
        if (user != null) {
            userRepository.delete(user);
        }
    }

    public StudentDTO mapToDTOWithSummary(Student student) {
        Optional<Performance> perf = performanceRepository.findByStudentIdAndSemester(student.getId(), student.getSemester());
        Double avgAtt = attendanceRepository.getAverageAttendanceByStudentId(student.getId());
        Optional<Prediction> pred = predictionRepository.findTopByStudentIdOrderByPredictionDateDesc(student.getId());

        return StudentDTO.builder()
                .id(student.getId())
                .userId(student.getUser() != null ? student.getUser().getId() : null)
                .rollNumber(student.getRollNumber())
                .name(student.getName())
                .email(student.getEmail())
                .phone(student.getPhone())
                .department(student.getDepartment())
                .semester(student.getSemester())
                .section(student.getSection())
                .dateOfBirth(student.getDateOfBirth())
                .address(student.getAddress())
                .currentGpa(perf.map(Performance::getGpa).orElse(BigDecimal.ZERO))
                .overallPercentage(perf.map(Performance::getPercentage).orElse(BigDecimal.ZERO))
                .attendancePercentage(avgAtt != null ? BigDecimal.valueOf(avgAtt).setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO)
                .riskLevel(pred.map(p -> p.getRiskLevel().name()).orElse("LOW_RISK"))
                .predictedScore(pred.map(Prediction::getPredictedScore).orElse(null))
                .predictedGrade(pred.map(Prediction::getPredictedGrade).orElse(null))
                .build();
    }
}
