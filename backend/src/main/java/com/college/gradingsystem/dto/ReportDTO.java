package com.college.gradingsystem.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class ReportDTO {
    private String reportTitle;
    private String institutionName;
    private String academicYear;
    private Integer semester;
    private LocalDateTime generatedAt;
    private String generatedBy;
    private StudentDTO student;
    private PerformanceDTO performance;
    private List<MarkResponseDTO> marks;
    private List<AttendanceDTO> attendanceList;
    private MLPredictionResponseDTO.PredictionDetail prediction;
    private List<RecommendationDTO> recommendations;
    private BigDecimal semesterGpa;
    private BigDecimal cumulativePercentage;
    private String finalVerdict;

    public ReportDTO() {}

    public ReportDTO(String reportTitle, String institutionName, String academicYear, Integer semester,
                     LocalDateTime generatedAt, String generatedBy, StudentDTO student, PerformanceDTO performance,
                     List<MarkResponseDTO> marks, List<AttendanceDTO> attendanceList,
                     MLPredictionResponseDTO.PredictionDetail prediction, List<RecommendationDTO> recommendations,
                     BigDecimal semesterGpa, BigDecimal cumulativePercentage, String finalVerdict) {
        this.reportTitle = reportTitle;
        this.institutionName = institutionName;
        this.academicYear = academicYear;
        this.semester = semester;
        this.generatedAt = generatedAt;
        this.generatedBy = generatedBy;
        this.student = student;
        this.performance = performance;
        this.marks = marks;
        this.attendanceList = attendanceList;
        this.prediction = prediction;
        this.recommendations = recommendations;
        this.semesterGpa = semesterGpa;
        this.cumulativePercentage = cumulativePercentage;
        this.finalVerdict = finalVerdict;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String reportTitle;
        private String institutionName;
        private String academicYear;
        private Integer semester;
        private LocalDateTime generatedAt;
        private String generatedBy;
        private StudentDTO student;
        private PerformanceDTO performance;
        private List<MarkResponseDTO> marks;
        private List<AttendanceDTO> attendanceList;
        private MLPredictionResponseDTO.PredictionDetail prediction;
        private List<RecommendationDTO> recommendations;
        private BigDecimal semesterGpa;
        private BigDecimal cumulativePercentage;
        private String finalVerdict;

        public Builder reportTitle(String reportTitle) { this.reportTitle = reportTitle; return this; }
        public Builder institutionName(String institutionName) { this.institutionName = institutionName; return this; }
        public Builder academicYear(String academicYear) { this.academicYear = academicYear; return this; }
        public Builder semester(Integer semester) { this.semester = semester; return this; }
        public Builder generatedAt(LocalDateTime generatedAt) { this.generatedAt = generatedAt; return this; }
        public Builder generatedBy(String generatedBy) { this.generatedBy = generatedBy; return this; }
        public Builder student(StudentDTO student) { this.student = student; return this; }
        public Builder performance(PerformanceDTO performance) { this.performance = performance; return this; }
        public Builder marks(List<MarkResponseDTO> marks) { this.marks = marks; return this; }
        public Builder attendanceList(List<AttendanceDTO> attendanceList) { this.attendanceList = attendanceList; return this; }
        public Builder prediction(MLPredictionResponseDTO.PredictionDetail prediction) { this.prediction = prediction; return this; }
        public Builder recommendations(List<RecommendationDTO> recommendations) { this.recommendations = recommendations; return this; }
        public Builder semesterGpa(BigDecimal semesterGpa) { this.semesterGpa = semesterGpa; return this; }
        public Builder cumulativePercentage(BigDecimal cumulativePercentage) { this.cumulativePercentage = cumulativePercentage; return this; }
        public Builder finalVerdict(String finalVerdict) { this.finalVerdict = finalVerdict; return this; }

        public ReportDTO build() {
            return new ReportDTO(reportTitle, institutionName, academicYear, semester, generatedAt, generatedBy, student, performance, marks, attendanceList, prediction, recommendations, semesterGpa, cumulativePercentage, finalVerdict);
        }
    }

    public String getReportTitle() { return reportTitle; }
    public void setReportTitle(String reportTitle) { this.reportTitle = reportTitle; }
    public String getInstitutionName() { return institutionName; }
    public void setInstitutionName(String institutionName) { this.institutionName = institutionName; }
    public String getAcademicYear() { return academicYear; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }
    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }
    public LocalDateTime getGeneratedAt() { return generatedAt; }
    public void setGeneratedAt(LocalDateTime generatedAt) { this.generatedAt = generatedAt; }
    public String getGeneratedBy() { return generatedBy; }
    public void setGeneratedBy(String generatedBy) { this.generatedBy = generatedBy; }
    public StudentDTO getStudent() { return student; }
    public void setStudent(StudentDTO student) { this.student = student; }
    public PerformanceDTO getPerformance() { return performance; }
    public void setPerformance(PerformanceDTO performance) { this.performance = performance; }
    public List<MarkResponseDTO> getMarks() { return marks; }
    public void setMarks(List<MarkResponseDTO> marks) { this.marks = marks; }
    public List<AttendanceDTO> getAttendanceList() { return attendanceList; }
    public void setAttendanceList(List<AttendanceDTO> attendanceList) { this.attendanceList = attendanceList; }
    public MLPredictionResponseDTO.PredictionDetail getPrediction() { return prediction; }
    public void setPrediction(MLPredictionResponseDTO.PredictionDetail prediction) { this.prediction = prediction; }
    public List<RecommendationDTO> getRecommendations() { return recommendations; }
    public void setRecommendations(List<RecommendationDTO> recommendations) { this.recommendations = recommendations; }
    public BigDecimal getSemesterGpa() { return semesterGpa; }
    public void setSemesterGpa(BigDecimal semesterGpa) { this.semesterGpa = semesterGpa; }
    public BigDecimal getCumulativePercentage() { return cumulativePercentage; }
    public void setCumulativePercentage(BigDecimal cumulativePercentage) { this.cumulativePercentage = cumulativePercentage; }
    public String getFinalVerdict() { return finalVerdict; }
    public void setFinalVerdict(String finalVerdict) { this.finalVerdict = finalVerdict; }
}
