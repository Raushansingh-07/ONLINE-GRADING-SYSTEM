package com.college.gradingsystem.service;

import com.college.gradingsystem.dto.AuthRequest;
import com.college.gradingsystem.dto.AuthResponse;
import com.college.gradingsystem.dto.RegisterRequest;
import com.college.gradingsystem.entity.Role;
import com.college.gradingsystem.entity.Student;
import com.college.gradingsystem.entity.Teacher;
import com.college.gradingsystem.entity.User;
import com.college.gradingsystem.exception.BadRequestException;
import com.college.gradingsystem.repository.StudentRepository;
import com.college.gradingsystem.repository.TeacherRepository;
import com.college.gradingsystem.repository.UserRepository;
import com.college.gradingsystem.security.JwtTokenProvider;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;

    public AuthService(AuthenticationManager authenticationManager, UserRepository userRepository,
                       StudentRepository studentRepository, TeacherRepository teacherRepository,
                       PasswordEncoder passwordEncoder, JwtTokenProvider tokenProvider) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
    }

    public AuthResponse login(AuthRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = tokenProvider.generateToken(authentication);

        User user = userRepository.findByUsername(request.getUsername())
                .or(() -> userRepository.findByEmail(request.getUsername()))
                .orElseThrow(() -> new BadRequestException("User not found"));

        Long studentId = null;
        Long teacherId = null;
        String rollNumber = null;
        String department = null;
        Integer semester = null;

        if (user.getRole() == Role.STUDENT) {
            Optional<Student> s = studentRepository.findByUserId(user.getId());
            if (s.isPresent()) {
                studentId = s.get().getId();
                rollNumber = s.get().getRollNumber();
                department = s.get().getDepartment();
                semester = s.get().getSemester();
            }
        } else if (user.getRole() == Role.TEACHER) {
            Optional<Teacher> t = teacherRepository.findByUserId(user.getId());
            if (t.isPresent()) {
                teacherId = t.get().getId();
                department = t.get().getDepartment();
            }
        }

        return AuthResponse.builder()
                .token(jwt)
                .userId(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .role(user.getRole())
                .studentId(studentId)
                .teacherId(teacherId)
                .rollNumber(rollNumber)
                .department(department)
                .semester(semester)
                .build();
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("Username is already taken!");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email is already in use!");
        }

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .fullName(request.getFullName())
                .role(request.getRole() != null ? request.getRole() : Role.STUDENT)
                .isActive(true)
                .build();

        User savedUser = userRepository.save(user);

        Long studentId = null;
        Long teacherId = null;

        if (user.getRole() == Role.STUDENT) {
            Student student = Student.builder()
                    .user(savedUser)
                    .rollNumber(request.getRollNumber() != null ? request.getRollNumber() : "CS2024-" + (System.currentTimeMillis() % 1000))
                    .name(request.getFullName())
                    .email(request.getEmail())
                    .phone(request.getPhone())
                    .department(request.getDepartment() != null ? request.getDepartment() : "Computer Science")
                    .semester(request.getSemester() != null ? request.getSemester() : 1)
                    .section(request.getSection() != null ? request.getSection() : "A")
                    .dateOfBirth(request.getDateOfBirth())
                    .build();
            Student savedStudent = studentRepository.save(student);
            studentId = savedStudent.getId();
        } else if (user.getRole() == Role.TEACHER) {
            Teacher teacher = Teacher.builder()
                    .user(savedUser)
                    .employeeCode(request.getEmployeeCode() != null ? request.getEmployeeCode() : "EMP-" + (System.currentTimeMillis() % 1000))
                    .name(request.getFullName())
                    .email(request.getEmail())
                    .phone(request.getPhone())
                    .department(request.getDepartment() != null ? request.getDepartment() : "Computer Science")
                    .designation(request.getDesignation() != null ? request.getDesignation() : "Assistant Professor")
                    .build();
            Teacher savedTeacher = teacherRepository.save(teacher);
            teacherId = savedTeacher.getId();
        }

        return login(new AuthRequest(request.getUsername(), request.getPassword()));
    }
}
