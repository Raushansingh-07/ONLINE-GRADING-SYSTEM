package com.college.gradingsystem.controller;

import com.college.gradingsystem.config.GradeScaleConfig;
import com.college.gradingsystem.dto.ApiResponse;
import com.college.gradingsystem.service.GradeCalculationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/grades")
public class GradeController {

    private final GradeCalculationService gradeCalculationService;
    private final GradeScaleConfig gradeScaleConfig;

    public GradeController(GradeCalculationService gradeCalculationService, GradeScaleConfig gradeScaleConfig) {
        this.gradeCalculationService = gradeCalculationService;
        this.gradeScaleConfig = gradeScaleConfig;
    }

    @GetMapping("/scale")
    public ResponseEntity<ApiResponse<GradeScaleConfig>> getGradeScale() {
        return ResponseEntity.ok(ApiResponse.ok(gradeScaleConfig, "Grading scale retrieved successfully"));
    }

    @GetMapping("/calculate-preview")
    public ResponseEntity<ApiResponse<Map<String, Object>>> previewGrade(
            @RequestParam(defaultValue = "0") BigDecimal internal,
            @RequestParam(defaultValue = "0") BigDecimal assignment,
            @RequestParam(defaultValue = "0") BigDecimal practical,
            @RequestParam(defaultValue = "0") BigDecimal midterm,
            @RequestParam(defaultValue = "0") BigDecimal finalExam) {

        BigDecimal total = gradeCalculationService.calculateTotalMarks(internal, assignment, practical, midterm, finalExam);
        BigDecimal pct = gradeCalculationService.calculatePercentage(total, BigDecimal.valueOf(100.0));
        GradeCalculationService.GradeResult res = gradeCalculationService.determineGrade(pct);

        Map<String, Object> map = new HashMap<>();
        map.put("totalMarks", total);
        map.put("percentage", pct);
        map.put("grade", res.getGrade());
        map.put("gradePoint", res.getGradePoint());
        map.put("isPassed", res.isPassed());

        return ResponseEntity.ok(ApiResponse.ok(map, "Grade preview computed"));
    }
}
