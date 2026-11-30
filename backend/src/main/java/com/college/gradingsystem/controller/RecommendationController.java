package com.college.gradingsystem.controller;

import com.college.gradingsystem.dto.ApiResponse;
import com.college.gradingsystem.dto.RecommendationDTO;
import com.college.gradingsystem.service.RecommendationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {

    private final RecommendationService recommendationService;

    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<ApiResponse<List<RecommendationDTO>>> getRecommendationsByStudent(@PathVariable Long studentId) {
        List<RecommendationDTO> list = recommendationService.getRecommendationsByStudent(studentId);
        return ResponseEntity.ok(ApiResponse.ok(list, "AI recommendations retrieved"));
    }

    @PatchMapping("/{id}/read")
    public ResponseEntity<ApiResponse<String>> markAsRead(@PathVariable Long id) {
        recommendationService.markAsRead(id);
        return ResponseEntity.ok(ApiResponse.ok("Updated", "Recommendation marked as read"));
    }
}
