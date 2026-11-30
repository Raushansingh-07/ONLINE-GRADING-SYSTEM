package com.college.gradingsystem.controller;

import com.college.gradingsystem.dto.AnalyticsSummaryDTO;
import com.college.gradingsystem.dto.ApiResponse;
import com.college.gradingsystem.service.AnalyticsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<AnalyticsSummaryDTO>> getAnalyticsSummary() {
        AnalyticsSummaryDTO summary = analyticsService.getSystemAnalytics();
        return ResponseEntity.ok(ApiResponse.ok(summary, "System analytics retrieved"));
    }

    @GetMapping("/public-summary")
    public ResponseEntity<ApiResponse<AnalyticsSummaryDTO>> getPublicAnalyticsSummary() {
        AnalyticsSummaryDTO summary = analyticsService.getSystemAnalytics();
        return ResponseEntity.ok(ApiResponse.ok(summary, "Public analytics retrieved"));
    }
}
