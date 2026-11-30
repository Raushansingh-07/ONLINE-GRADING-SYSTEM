package com.college.gradingsystem.service;

import com.college.gradingsystem.dto.SubjectDTO;
import com.college.gradingsystem.dto.TeacherDTO;
import com.college.gradingsystem.entity.Role;
import com.college.gradingsystem.entity.Subject;
import com.college.gradingsystem.entity.Teacher;
import com.college.gradingsystem.entity.User;
import com.college.gradingsystem.exception.BadRequestException;
import com.college.gradingsystem.exception.ResourceNotFoundException;
import com.college.gradingsystem.repository.SubjectRepository;
import com.college.gradingsystem.repository.TeacherRepository;
import com.college.gradingsystem.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final UserRepository userRepository;
    private final SubjectRepository subjectRepository;
    private final PasswordEncoder passwordEncoder;

    public TeacherService(TeacherRepository teacherRepository, UserRepository userRepository,
                          SubjectRepository subjectRepository, PasswordEncoder passwordEncoder) {
        this.teacherRepository = teacherRepository;
        this.userRepository = userRepository;
        this.subjectRepository = subjectRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<TeacherDTO> getAllTeachers() {
        return teacherRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public TeacherDTO getTeacherById(Long id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with ID: " + id));
        return mapToDTO(teacher);
    }

    public TeacherDTO getTeacherByUserId(Long userId) {
        Teacher teacher = teacherRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher profile not found for user ID: " + userId));
        return mapToDTO(teacher);
    }

    @Transactional
    public TeacherDTO createTeacher(TeacherDTO dto) {
        if (teacherRepository.findByEmployeeCode(dto.getEmployeeCode()).isPresent()) {
            throw new BadRequestException("Employee code already exists: " + dto.getEmployeeCode());
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new BadRequestException("Email already in use: " + dto.getEmail());
        }

        User user = User.builder()
                .username(dto.getEmployeeCode().toLowerCase().replace("-", "_"))
                .email(dto.getEmail())
                .fullName(dto.getName())
                .password(passwordEncoder.encode("teacher123"))
                .role(Role.TEACHER)
                .isActive(true)
                .build();
        User savedUser = userRepository.save(user);

        Teacher teacher = Teacher.builder()
                .user(savedUser)
                .employeeCode(dto.getEmployeeCode())
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .department(dto.getDepartment() != null ? dto.getDepartment() : "Computer Science")
                .designation(dto.getDesignation() != null ? dto.getDesignation() : "Assistant Professor")
                .build();

        Teacher saved = teacherRepository.save(teacher);
        return mapToDTO(saved);
    }

    @Transactional
    public TeacherDTO updateTeacher(Long id, TeacherDTO dto) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with ID: " + id));

        teacher.setName(dto.getName());
        teacher.setPhone(dto.getPhone());
        teacher.setDepartment(dto.getDepartment());
        teacher.setDesignation(dto.getDesignation());

        if (teacher.getUser() != null) {
            teacher.getUser().setFullName(dto.getName());
            userRepository.save(teacher.getUser());
        }

        return mapToDTO(teacherRepository.save(teacher));
    }

    @Transactional
    public void deleteTeacher(Long id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with ID: " + id));
        User user = teacher.getUser();
        teacherRepository.delete(teacher);
        if (user != null) {
            userRepository.delete(user);
        }
    }

    public TeacherDTO mapToDTO(Teacher teacher) {
        List<Subject> subjects = subjectRepository.findByTeacherId(teacher.getId());
        List<SubjectDTO> subjectDTOs = subjects.stream()
                .map(s -> SubjectDTO.builder()
                        .id(s.getId())
                        .subjectCode(s.getSubjectCode())
                        .subjectName(s.getSubjectName())
                        .credits(s.getCredits())
                        .semester(s.getSemester())
                        .department(s.getDepartment())
                        .teacherId(teacher.getId())
                        .teacherName(teacher.getName())
                        .build())
                .collect(Collectors.toList());

        return TeacherDTO.builder()
                .id(teacher.getId())
                .userId(teacher.getUser() != null ? teacher.getUser().getId() : null)
                .employeeCode(teacher.getEmployeeCode())
                .name(teacher.getName())
                .email(teacher.getEmail())
                .phone(teacher.getPhone())
                .department(teacher.getDepartment())
                .designation(teacher.getDesignation())
                .assignedSubjects(subjectDTOs)
                .build();
    }
}
