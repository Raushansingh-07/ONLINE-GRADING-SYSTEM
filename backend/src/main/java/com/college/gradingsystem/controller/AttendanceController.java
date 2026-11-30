package com.college.gradingsystem.controller;

import com.college.gradingsystem.dto.ApiResponse;
import com.college.gradingsystem.dto.AttendanceDTO;
import com.college.gradingsystem.service.AttendanceService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<ApiResponse<AttendanceDTO>> recordAttendance(@Valid @RequestBody AttendanceDTO dto) {
        AttendanceDTO saved = attendanceService.recordAttendance(dto);
        return ResponseEntity.ok(ApiResponse.ok(saved, "Attendance recorded successfully"));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<ApiResponse<List<AttendanceDTO>>> getAttendanceByStudent(@PathVariable Long studentId) {
        List<AttendanceDTO> list = attendanceService.getAttendanceByStudent(studentId);
        return ResponseEntity.ok(ApiResponse.ok(list, "Attendance records retrieved"));
    }

    @GetMapping("/subject/{subjectId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<ApiResponse<List<AttendanceDTO>>> getAttendanceBySubject(@PathVariable Long subjectId) {
        List<AttendanceDTO> list = attendanceService.getAttendanceBySubject(subjectId);
        return ResponseEntity.ok(ApiResponse.ok(list, "Attendance records retrieved"));
    }
}
