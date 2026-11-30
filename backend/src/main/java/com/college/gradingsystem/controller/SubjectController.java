package com.college.gradingsystem.controller;

import com.college.gradingsystem.dto.ApiResponse;
import com.college.gradingsystem.dto.SubjectDTO;
import com.college.gradingsystem.service.SubjectService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<SubjectDTO>>> getAllSubjects(
            @RequestParam(required = false) Integer semester,
            @RequestParam(required = false) Long teacherId) {
        List<SubjectDTO> list;
        if (semester != null) {
            list = subjectService.getSubjectsBySemester(semester);
        } else if (teacherId != null) {
            list = subjectService.getSubjectsByTeacher(teacherId);
        } else {
            list = subjectService.getAllSubjects();
        }
        return ResponseEntity.ok(ApiResponse.ok(list, "Subjects retrieved successfully"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SubjectDTO>> getSubjectById(@PathVariable Long id) {
        SubjectDTO dto = subjectService.getSubjectById(id);
        return ResponseEntity.ok(ApiResponse.ok(dto, "Subject retrieved successfully"));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SubjectDTO>> createSubject(@Valid @RequestBody SubjectDTO dto) {
        SubjectDTO created = subjectService.createSubject(dto);
        return ResponseEntity.ok(ApiResponse.ok(created, "Subject created successfully"));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SubjectDTO>> updateSubject(@PathVariable Long id, @Valid @RequestBody SubjectDTO dto) {
        SubjectDTO updated = subjectService.updateSubject(id, dto);
        return ResponseEntity.ok(ApiResponse.ok(updated, "Subject updated successfully"));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deleteSubject(@PathVariable Long id) {
        subjectService.deleteSubject(id);
        return ResponseEntity.ok(ApiResponse.ok("Deleted successfully", "Subject removed successfully"));
    }
}
