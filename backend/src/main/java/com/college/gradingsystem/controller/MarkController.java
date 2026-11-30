package com.college.gradingsystem.controller;

import com.college.gradingsystem.dto.ApiResponse;
import com.college.gradingsystem.dto.MarkRequestDTO;
import com.college.gradingsystem.dto.MarkResponseDTO;
import com.college.gradingsystem.security.UserPrincipal;
import com.college.gradingsystem.service.MarkService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marks")
public class MarkController {

    private final MarkService markService;

    public MarkController(MarkService markService) {
        this.markService = markService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<ApiResponse<MarkResponseDTO>> saveMark(
            @Valid @RequestBody MarkRequestDTO dto,
            @AuthenticationPrincipal UserPrincipal principal) {
        Long userId = principal != null ? principal.getId() : null;
        MarkResponseDTO saved = markService.saveOrUpdateMark(dto, userId);
        return ResponseEntity.ok(ApiResponse.ok(saved, "Marks saved & grades computed successfully"));
    }

    @PostMapping("/batch")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<ApiResponse<List<MarkResponseDTO>>> saveBatchMarks(
            @RequestBody List<MarkRequestDTO> dtoList,
            @AuthenticationPrincipal UserPrincipal principal) {
        Long userId = principal != null ? principal.getId() : null;
        List<MarkResponseDTO> results = dtoList.stream()
                .map(dto -> markService.saveOrUpdateMark(dto, userId))
                .toList();
        return ResponseEntity.ok(ApiResponse.ok(results, "Batch marks processed & grades updated"));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<ApiResponse<List<MarkResponseDTO>>> getMarksByStudent(@PathVariable Long studentId) {
        List<MarkResponseDTO> list = markService.getMarksByStudent(studentId);
        return ResponseEntity.ok(ApiResponse.ok(list, "Marks retrieved successfully"));
    }

    @GetMapping("/subject/{subjectId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<ApiResponse<List<MarkResponseDTO>>> getMarksBySubject(@PathVariable Long subjectId) {
        List<MarkResponseDTO> list = markService.getMarksBySubject(subjectId);
        return ResponseEntity.ok(ApiResponse.ok(list, "Subject marks retrieved successfully"));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deleteMark(@PathVariable Long id) {
        markService.deleteMark(id);
        return ResponseEntity.ok(ApiResponse.ok("Deleted successfully", "Mark record deleted"));
    }
}
