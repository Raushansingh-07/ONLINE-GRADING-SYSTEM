package com.college.gradingsystem.controller;

import com.college.gradingsystem.dto.ApiResponse;
import com.college.gradingsystem.dto.StudentDTO;
import com.college.gradingsystem.security.UserPrincipal;
import com.college.gradingsystem.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<ApiResponse<List<StudentDTO>>> getAllStudents(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Integer semester) {
        List<StudentDTO> list;
        if (search != null && !search.trim().isEmpty()) {
            list = studentService.searchStudents(search);
        } else if (semester != null) {
            list = studentService.getStudentsBySemester(semester);
        } else {
            list = studentService.getAllStudents();
        }
        return ResponseEntity.ok(ApiResponse.ok(list, "Students retrieved successfully"));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER') or (hasRole('STUDENT') and @studentSecurity.isCurrentUserStudent(#id, authentication))")
    public ResponseEntity<ApiResponse<StudentDTO>> getStudentById(@PathVariable Long id) {
        StudentDTO dto = studentService.getStudentById(id);
        return ResponseEntity.ok(ApiResponse.ok(dto, "Student retrieved successfully"));
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ApiResponse<StudentDTO>> getMyProfile(@AuthenticationPrincipal UserPrincipal principal) {
        StudentDTO dto = studentService.getStudentByUserId(principal.getId());
        return ResponseEntity.ok(ApiResponse.ok(dto, "Profile retrieved successfully"));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<StudentDTO>> createStudent(@Valid @RequestBody StudentDTO dto) {
        StudentDTO created = studentService.createStudent(dto);
        return ResponseEntity.ok(ApiResponse.ok(created, "Student created successfully"));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<StudentDTO>> updateStudent(@PathVariable Long id, @Valid @RequestBody StudentDTO dto) {
        StudentDTO updated = studentService.updateStudent(id, dto);
        return ResponseEntity.ok(ApiResponse.ok(updated, "Student updated successfully"));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok(ApiResponse.ok("Deleted successfully", "Student removed successfully"));
    }
}
