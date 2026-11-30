package com.college.gradingsystem.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "predictions")
public class Prediction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prediction_id")
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @Column(name = "predicted_score", precision = 5, scale = 2, nullable = false)
    private BigDecimal predictedScore;

    @Column(name = "predicted_grade", nullable = false, length = 5)
    private String predictedGrade;

    @Enumerated(EnumType.STRING)
    @Column(name = "risk_level", nullable = false, length = 20)
    private RiskLevel riskLevel;

    @Column(name = "confidence_score", precision = 5, scale = 2)
    private BigDecimal confidenceScore = BigDecimal.valueOf(0.85);

    @Column(name = "model_version", length = 50)
    private String modelVersion = "v1.0-randomforest";

    @Column(name = "prediction_factors", columnDefinition = "TEXT")
    private String predictionFactors;

    @CreationTimestamp
    @Column(name = "prediction_date")
    private LocalDateTime predictionDate;

    public enum RiskLevel {
        LOW_RISK,
        MEDIUM_RISK,
        HIGH_RISK
    }

    public Prediction() {}

    public Prediction(Long id, Student student, BigDecimal predictedScore, String predictedGrade,
                      RiskLevel riskLevel, BigDecimal confidenceScore, String modelVersion,
                      String predictionFactors, LocalDateTime predictionDate) {
        this.id = id;
        this.student = student;
        this.predictedScore = predictedScore;
        this.predictedGrade = predictedGrade;
        this.riskLevel = riskLevel;
        this.confidenceScore = confidenceScore != null ? confidenceScore : BigDecimal.valueOf(0.85);
        this.modelVersion = modelVersion != null ? modelVersion : "v1.0-randomforest";
        this.predictionFactors = predictionFactors;
        this.predictionDate = predictionDate;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private Student student;
        private BigDecimal predictedScore;
        private String predictedGrade;
        private RiskLevel riskLevel;
        private BigDecimal confidenceScore = BigDecimal.valueOf(0.85);
        private String modelVersion = "v1.0-randomforest";
        private String predictionFactors;
        private LocalDateTime predictionDate;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder student(Student student) { this.student = student; return this; }
        public Builder predictedScore(BigDecimal predictedScore) { this.predictedScore = predictedScore; return this; }
        public Builder predictedGrade(String predictedGrade) { this.predictedGrade = predictedGrade; return this; }
        public Builder riskLevel(RiskLevel riskLevel) { this.riskLevel = riskLevel; return this; }
        public Builder confidenceScore(BigDecimal confidenceScore) { this.confidenceScore = confidenceScore; return this; }
        public Builder modelVersion(String modelVersion) { this.modelVersion = modelVersion; return this; }
        public Builder predictionFactors(String predictionFactors) { this.predictionFactors = predictionFactors; return this; }
        public Builder predictionDate(LocalDateTime predictionDate) { this.predictionDate = predictionDate; return this; }

        public Prediction build() {
            return new Prediction(id, student, predictedScore, predictedGrade, riskLevel, confidenceScore, modelVersion, predictionFactors, predictionDate);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public BigDecimal getPredictedScore() { return predictedScore; }
    public void setPredictedScore(BigDecimal predictedScore) { this.predictedScore = predictedScore; }
    public String getPredictedGrade() { return predictedGrade; }
    public void setPredictedGrade(String predictedGrade) { this.predictedGrade = predictedGrade; }
    public RiskLevel getRiskLevel() { return riskLevel; }
    public void setRiskLevel(RiskLevel riskLevel) { this.riskLevel = riskLevel; }
    public BigDecimal getConfidenceScore() { return confidenceScore; }
    public void setConfidenceScore(BigDecimal confidenceScore) { this.confidenceScore = confidenceScore; }
    public String getModelVersion() { return modelVersion; }
    public void setModelVersion(String modelVersion) { this.modelVersion = modelVersion; }
    public String getPredictionFactors() { return predictionFactors; }
    public void setPredictionFactors(String predictionFactors) { this.predictionFactors = predictionFactors; }
    public LocalDateTime getPredictionDate() { return predictionDate; }
    public void setPredictionDate(LocalDateTime predictionDate) { this.predictionDate = predictionDate; }
}
