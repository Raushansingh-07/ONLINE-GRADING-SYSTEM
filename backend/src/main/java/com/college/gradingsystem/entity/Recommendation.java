package com.college.gradingsystem.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "recommendations")
public class Recommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "recommendation_id")
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prediction_id")
    private Prediction prediction;

    @Column(name = "recommendation_text", columnDefinition = "TEXT", nullable = false)
    private String recommendationText;

    @Enumerated(EnumType.STRING)
    @Column(name = "recommendation_type", nullable = false, length = 30)
    private RecommendationType recommendationType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Priority priority = Priority.MEDIUM;

    @Column(name = "is_read", nullable = false)
    private Boolean isRead = false;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public enum RecommendationType {
        ATTENDANCE,
        SUBJECT_FOCUS,
        INTERNAL_MARKS,
        PRACTICAL,
        GENERAL_STUDY,
        POSITIVE_REINFORCEMENT
    }

    public enum Priority {
        HIGH,
        MEDIUM,
        LOW
    }

    public Recommendation() {}

    public Recommendation(Long id, Student student, Prediction prediction, String recommendationText,
                          RecommendationType recommendationType, Priority priority, Boolean isRead, LocalDateTime createdAt) {
        this.id = id;
        this.student = student;
        this.prediction = prediction;
        this.recommendationText = recommendationText;
        this.recommendationType = recommendationType;
        this.priority = priority != null ? priority : Priority.MEDIUM;
        this.isRead = isRead != null ? isRead : false;
        this.createdAt = createdAt;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private Student student;
        private Prediction prediction;
        private String recommendationText;
        private RecommendationType recommendationType;
        private Priority priority = Priority.MEDIUM;
        private Boolean isRead = false;
        private LocalDateTime createdAt;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder student(Student student) { this.student = student; return this; }
        public Builder prediction(Prediction prediction) { this.prediction = prediction; return this; }
        public Builder recommendationText(String recommendationText) { this.recommendationText = recommendationText; return this; }
        public Builder recommendationType(RecommendationType recommendationType) { this.recommendationType = recommendationType; return this; }
        public Builder priority(Priority priority) { this.priority = priority; return this; }
        public Builder isRead(Boolean isRead) { this.isRead = isRead; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public Recommendation build() {
            return new Recommendation(id, student, prediction, recommendationText, recommendationType, priority, isRead, createdAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Prediction getPrediction() { return prediction; }
    public void setPrediction(Prediction prediction) { this.prediction = prediction; }
    public String getRecommendationText() { return recommendationText; }
    public void setRecommendationText(String recommendationText) { this.recommendationText = recommendationText; }
    public RecommendationType getRecommendationType() { return recommendationType; }
    public void setRecommendationType(RecommendationType recommendationType) { this.recommendationType = recommendationType; }
    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }
    public Boolean getIsRead() { return isRead; }
    public void setIsRead(Boolean isRead) { this.isRead = isRead; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
