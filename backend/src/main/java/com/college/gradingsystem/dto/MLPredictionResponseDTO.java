package com.college.gradingsystem.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class MLPredictionResponseDTO {
    private boolean success;

    @JsonProperty("student_id")
    private Long studentId;

    @JsonProperty("student_name")
    private String studentName;

    @JsonProperty("roll_number")
    private String rollNumber;

    private PredictionDetail prediction;
    private List<RecommendationDetail> recommendations;
    private LocalDateTime timestamp;

    public static class PredictionDetail {
        @JsonProperty("predicted_score")
        private BigDecimal predictedScore;

        @JsonProperty("predicted_grade")
        private String predictedGrade;

        @JsonProperty("risk_level")
        private String riskLevel;

        @JsonProperty("confidence_score")
        private BigDecimal confidenceScore;

        @JsonProperty("model_version")
        private String modelVersion;

        private Map<String, Object> factors;

        public PredictionDetail() {}

        public PredictionDetail(BigDecimal predictedScore, String predictedGrade, String riskLevel,
                                BigDecimal confidenceScore, String modelVersion, Map<String, Object> factors) {
            this.predictedScore = predictedScore;
            this.predictedGrade = predictedGrade;
            this.riskLevel = riskLevel;
            this.confidenceScore = confidenceScore;
            this.modelVersion = modelVersion;
            this.factors = factors;
        }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private BigDecimal predictedScore;
            private String predictedGrade;
            private String riskLevel;
            private BigDecimal confidenceScore;
            private String modelVersion;
            private Map<String, Object> factors;

            public Builder predictedScore(BigDecimal predictedScore) { this.predictedScore = predictedScore; return this; }
            public Builder predictedGrade(String predictedGrade) { this.predictedGrade = predictedGrade; return this; }
            public Builder riskLevel(String riskLevel) { this.riskLevel = riskLevel; return this; }
            public Builder confidenceScore(BigDecimal confidenceScore) { this.confidenceScore = confidenceScore; return this; }
            public Builder modelVersion(String modelVersion) { this.modelVersion = modelVersion; return this; }
            public Builder factors(Map<String, Object> factors) { this.factors = factors; return this; }

            public PredictionDetail build() {
                return new PredictionDetail(predictedScore, predictedGrade, riskLevel, confidenceScore, modelVersion, factors);
            }
        }

        public BigDecimal getPredictedScore() { return predictedScore; }
        public void setPredictedScore(BigDecimal predictedScore) { this.predictedScore = predictedScore; }
        public String getPredictedGrade() { return predictedGrade; }
        public void setPredictedGrade(String predictedGrade) { this.predictedGrade = predictedGrade; }
        public String getRiskLevel() { return riskLevel; }
        public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }
        public BigDecimal getConfidenceScore() { return confidenceScore; }
        public void setConfidenceScore(BigDecimal confidenceScore) { this.confidenceScore = confidenceScore; }
        public String getModelVersion() { return modelVersion; }
        public void setModelVersion(String modelVersion) { this.modelVersion = modelVersion; }
        public Map<String, Object> getFactors() { return factors; }
        public void setFactors(Map<String, Object> factors) { this.factors = factors; }
    }

    public static class RecommendationDetail {
        private String type;
        private String priority;
        private String text;
        private String action;

        public RecommendationDetail() {}

        public RecommendationDetail(String type, String priority, String text, String action) {
            this.type = type;
            this.priority = priority;
            this.text = text;
            this.action = action;
        }

        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        public String getPriority() { return priority; }
        public void setPriority(String priority) { this.priority = priority; }
        public String getText() { return text; }
        public void setText(String text) { this.text = text; }
        public String getAction() { return action; }
        public void setAction(String action) { this.action = action; }
    }

    public MLPredictionResponseDTO() {}

    public MLPredictionResponseDTO(boolean success, Long studentId, String studentName, String rollNumber,
                                   PredictionDetail prediction, List<RecommendationDetail> recommendations,
                                   LocalDateTime timestamp) {
        this.success = success;
        this.studentId = studentId;
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.prediction = prediction;
        this.recommendations = recommendations;
        this.timestamp = timestamp;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private boolean success;
        private Long studentId;
        private String studentName;
        private String rollNumber;
        private PredictionDetail prediction;
        private List<RecommendationDetail> recommendations;
        private LocalDateTime timestamp;

        public Builder success(boolean success) { this.success = success; return this; }
        public Builder studentId(Long studentId) { this.studentId = studentId; return this; }
        public Builder studentName(String studentName) { this.studentName = studentName; return this; }
        public Builder rollNumber(String rollNumber) { this.rollNumber = rollNumber; return this; }
        public Builder prediction(PredictionDetail prediction) { this.prediction = prediction; return this; }
        public Builder recommendations(List<RecommendationDetail> recommendations) { this.recommendations = recommendations; return this; }
        public Builder timestamp(LocalDateTime timestamp) { this.timestamp = timestamp; return this; }

        public MLPredictionResponseDTO build() {
            return new MLPredictionResponseDTO(success, studentId, studentName, rollNumber, prediction, recommendations, timestamp);
        }
    }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
    public PredictionDetail getPrediction() { return prediction; }
    public void setPrediction(PredictionDetail prediction) { this.prediction = prediction; }
    public List<RecommendationDetail> getRecommendations() { return recommendations; }
    public void setRecommendations(List<RecommendationDetail> recommendations) { this.recommendations = recommendations; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
