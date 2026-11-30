package com.college.gradingsystem.controller;

import com.college.gradingsystem.dto.ApiResponse;
import com.college.gradingsystem.dto.MLPredictionResponseDTO;
import com.college.gradingsystem.dto.StudentDTO;
import com.college.gradingsystem.entity.Prediction;
import com.college.gradingsystem.exception.ResourceNotFoundException;
import com.college.gradingsystem.repository.PredictionRepository;
import com.college.gradingsystem.repository.StudentRepository;
import com.college.gradingsystem.service.MLService;
import com.college.gradingsystem.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/ml")
public class MLController {

    private final MLService mlService;
    private final PredictionRepository predictionRepository;
    private final StudentRepository studentRepository;
    private final StudentService studentService;

    public MLController(MLService mlService, PredictionRepository predictionRepository,
                        StudentRepository studentRepository, StudentService studentService) {
        this.mlService = mlService;
        this.predictionRepository = predictionRepository;
        this.studentRepository = studentRepository;
        this.studentService = studentService;
    }

    @PostMapping("/predict/student/{studentId}")
    public ResponseEntity<ApiResponse<MLPredictionResponseDTO>> predictForStudent(@PathVariable Long studentId) {
        MLPredictionResponseDTO response = mlService.predictAndSaveForStudent(studentId);
        return ResponseEntity.ok(ApiResponse.ok(response, "ML prediction and AI recommendations generated successfully"));
    }

    @PostMapping("/predict/batch")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<MLPredictionResponseDTO>>> batchPredictAllStudents() {
        List<StudentDTO> students = studentService.getAllStudents();
        List<MLPredictionResponseDTO> results = new ArrayList<>();

        for (StudentDTO s : students) {
            try {
                results.add(mlService.predictAndSaveForStudent(s.getId()));
            } catch (Exception ignored) {}
        }

        return ResponseEntity.ok(ApiResponse.ok(results, "Batch ML predictions processed for " + results.size() + " students"));
    }

    @GetMapping("/prediction/student/{studentId}")
    public ResponseEntity<ApiResponse<Prediction>> getLatestPredictionForStudent(@PathVariable Long studentId) {
        Prediction pred = predictionRepository.findTopByStudentIdOrderByPredictionDateDesc(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("No prediction records found for student ID: " + studentId));
        return ResponseEntity.ok(ApiResponse.ok(pred, "Latest ML prediction retrieved"));
    }
}
