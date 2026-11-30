package com.college.gradingsystem.controller;

import com.college.gradingsystem.dto.ApiResponse;
import com.college.gradingsystem.dto.ReportDTO;
import com.college.gradingsystem.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/transcript/student/{studentId}")
    public ResponseEntity<ApiResponse<ReportDTO>> getTranscript(
            @PathVariable Long studentId,
            @RequestParam(required = false) Integer semester) {
        ReportDTO report = reportService.generateStudentTranscript(studentId, semester);
        return ResponseEntity.ok(ApiResponse.ok(report, "Transcript generated successfully"));
    }
}
