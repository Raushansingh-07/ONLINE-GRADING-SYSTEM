package com.college.gradingsystem.controller;

import com.college.gradingsystem.dto.ApiResponse;
import com.college.gradingsystem.dto.PerformanceDTO;
import com.college.gradingsystem.service.PerformanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/performance")
public class PerformanceController {

    private final PerformanceService performanceService;

    public PerformanceController(PerformanceService performanceService) {
        this.performanceService = performanceService;
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<ApiResponse<PerformanceDTO>> getStudentPerformance(
            @PathVariable Long studentId,
            @RequestParam(required = false) Integer semester) {
        PerformanceDTO dto = performanceService.getPerformanceByStudentAndSemester(studentId, semester);
        return ResponseEntity.ok(ApiResponse.ok(dto, "Performance summary retrieved"));
    }

    @GetMapping("/student/{studentId}/history")
    public ResponseEntity<ApiResponse<List<PerformanceDTO>>> getStudentPerformanceHistory(@PathVariable Long studentId) {
        List<PerformanceDTO> list = performanceService.getAllPerformanceByStudent(studentId);
        return ResponseEntity.ok(ApiResponse.ok(list, "Performance history retrieved"));
    }

    @GetMapping("/leaderboard")
    public ResponseEntity<ApiResponse<List<PerformanceDTO>>> getLeaderboard(@RequestParam(defaultValue = "3") Integer semester) {
        List<PerformanceDTO> list = performanceService.getLeaderboard(semester);
        return ResponseEntity.ok(ApiResponse.ok(list, "Leaderboard retrieved successfully"));
    }
}
