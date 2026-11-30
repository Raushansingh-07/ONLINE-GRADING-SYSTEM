package com.college.gradingsystem.dto;

import com.college.gradingsystem.entity.Recommendation;
import java.time.LocalDateTime;

public class RecommendationDTO {
    private Long id;
    private Long studentId;
    private String studentName;
    private String rollNumber;
    private Long predictionId;
    private String recommendationText;
    private Recommendation.RecommendationType recommendationType;
    private Recommendation.Priority priority;
    private Boolean isRead;
    private LocalDateTime createdAt;

    public RecommendationDTO() {}

    public RecommendationDTO(Long id, Long studentId, String studentName, String rollNumber, Long predictionId,
                             String recommendationText, Recommendation.RecommendationType recommendationType,
                             Recommendation.Priority priority, Boolean isRead, LocalDateTime createdAt) {
        this.id = id;
        this.studentId = studentId;
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.predictionId = predictionId;
        this.recommendationText = recommendationText;
        this.recommendationType = recommendationType;
        this.priority = priority;
        this.isRead = isRead;
        this.createdAt = createdAt;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private Long studentId;
        private String studentName;
        private String rollNumber;
        private Long predictionId;
        private String recommendationText;
        private Recommendation.RecommendationType recommendationType;
        private Recommendation.Priority priority;
        private Boolean isRead;
        private LocalDateTime createdAt;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder studentId(Long studentId) { this.studentId = studentId; return this; }
        public Builder studentName(String studentName) { this.studentName = studentName; return this; }
        public Builder rollNumber(String rollNumber) { this.rollNumber = rollNumber; return this; }
        public Builder predictionId(Long predictionId) { this.predictionId = predictionId; return this; }
        public Builder recommendationText(String recommendationText) { this.recommendationText = recommendationText; return this; }
        public Builder recommendationType(Recommendation.RecommendationType recommendationType) { this.recommendationType = recommendationType; return this; }
        public Builder priority(Recommendation.Priority priority) { this.priority = priority; return this; }
        public Builder isRead(Boolean isRead) { this.isRead = isRead; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public RecommendationDTO build() {
            return new RecommendationDTO(id, studentId, studentName, rollNumber, predictionId, recommendationText, recommendationType, priority, isRead, createdAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
    public Long getPredictionId() { return predictionId; }
    public void setPredictionId(Long predictionId) { this.predictionId = predictionId; }
    public String getRecommendationText() { return recommendationText; }
    public void setRecommendationText(String recommendationText) { this.recommendationText = recommendationText; }
    public Recommendation.RecommendationType getRecommendationType() { return recommendationType; }
    public void setRecommendationType(Recommendation.RecommendationType recommendationType) { this.recommendationType = recommendationType; }
    public Recommendation.Priority getPriority() { return priority; }
    public void setPriority(Recommendation.Priority priority) { this.priority = priority; }
    public Boolean getIsRead() { return isRead; }
    public void setIsRead(Boolean isRead) { this.isRead = isRead; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
