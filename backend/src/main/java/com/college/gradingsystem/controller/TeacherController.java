package com.college.gradingsystem.controller;

import com.college.gradingsystem.dto.ApiResponse;
import com.college.gradingsystem.dto.TeacherDTO;
import com.college.gradingsystem.security.UserPrincipal;
import com.college.gradingsystem.service.TeacherService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<ApiResponse<List<TeacherDTO>>> getAllTeachers() {
        List<TeacherDTO> list = teacherService.getAllTeachers();
        return ResponseEntity.ok(ApiResponse.ok(list, "Teachers retrieved successfully"));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<ApiResponse<TeacherDTO>> getTeacherById(@PathVariable Long id) {
        TeacherDTO dto = teacherService.getTeacherById(id);
        return ResponseEntity.ok(ApiResponse.ok(dto, "Teacher retrieved successfully"));
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<ApiResponse<TeacherDTO>> getMyTeacherProfile(@AuthenticationPrincipal UserPrincipal principal) {
        TeacherDTO dto = teacherService.getTeacherByUserId(principal.getId());
        return ResponseEntity.ok(ApiResponse.ok(dto, "Profile retrieved successfully"));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<TeacherDTO>> createTeacher(@Valid @RequestBody TeacherDTO dto) {
        TeacherDTO created = teacherService.createTeacher(dto);
        return ResponseEntity.ok(ApiResponse.ok(created, "Teacher created successfully"));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<TeacherDTO>> updateTeacher(@PathVariable Long id, @Valid @RequestBody TeacherDTO dto) {
        TeacherDTO updated = teacherService.updateTeacher(id, dto);
        return ResponseEntity.ok(ApiResponse.ok(updated, "Teacher updated successfully"));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deleteTeacher(@PathVariable Long id) {
        teacherService.deleteTeacher(id);
        return ResponseEntity.ok(ApiResponse.ok("Deleted successfully", "Teacher removed successfully"));
    }
}
