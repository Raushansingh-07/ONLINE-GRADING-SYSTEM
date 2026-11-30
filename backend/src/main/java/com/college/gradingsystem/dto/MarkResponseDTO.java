package com.college.gradingsystem.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MarkResponseDTO {
    private Long id;
    private Long studentId;
    private String studentName;
    private String rollNumber;
    private Long subjectId;
    private String subjectCode;
    private String subjectName;
    private Integer credits;
    private BigDecimal internalMarks;
    private BigDecimal assignmentMarks;
    private BigDecimal practicalMarks;
    private BigDecimal midtermMarks;
    private BigDecimal finalExamMarks;
    private BigDecimal totalMarks;
    private BigDecimal percentage;
    private String grade;
    private BigDecimal gradePoint;
    private Boolean isPassed;
    private Long evaluatedBy;
    private String evaluatorName;
    private LocalDateTime evaluatedAt;

    public MarkResponseDTO() {}

    public MarkResponseDTO(Long id, Long studentId, String studentName, String rollNumber, Long subjectId,
                           String subjectCode, String subjectName, Integer credits, BigDecimal internalMarks,
                           BigDecimal assignmentMarks, BigDecimal practicalMarks, BigDecimal midtermMarks,
                           BigDecimal finalExamMarks, BigDecimal totalMarks, BigDecimal percentage, String grade,
                           BigDecimal gradePoint, Boolean isPassed, Long evaluatedBy, String evaluatorName,
                           LocalDateTime evaluatedAt) {
        this.id = id;
        this.studentId = studentId;
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.subjectId = subjectId;
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.credits = credits;
        this.internalMarks = internalMarks;
        this.assignmentMarks = assignmentMarks;
        this.practicalMarks = practicalMarks;
        this.midtermMarks = midtermMarks;
        this.finalExamMarks = finalExamMarks;
        this.totalMarks = totalMarks;
        this.percentage = percentage;
        this.grade = grade;
        this.gradePoint = gradePoint;
        this.isPassed = isPassed;
        this.evaluatedBy = evaluatedBy;
        this.evaluatorName = evaluatorName;
        this.evaluatedAt = evaluatedAt;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private Long studentId;
        private String studentName;
        private String rollNumber;
        private Long subjectId;
        private String subjectCode;
        private String subjectName;
        private Integer credits;
        private BigDecimal internalMarks;
        private BigDecimal assignmentMarks;
        private BigDecimal practicalMarks;
        private BigDecimal midtermMarks;
        private BigDecimal finalExamMarks;
        private BigDecimal totalMarks;
        private BigDecimal percentage;
        private String grade;
        private BigDecimal gradePoint;
        private Boolean isPassed;
        private Long evaluatedBy;
        private String evaluatorName;
        private LocalDateTime evaluatedAt;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder studentId(Long studentId) { this.studentId = studentId; return this; }
        public Builder studentName(String studentName) { this.studentName = studentName; return this; }
        public Builder rollNumber(String rollNumber) { this.rollNumber = rollNumber; return this; }
        public Builder subjectId(Long subjectId) { this.subjectId = subjectId; return this; }
        public Builder subjectCode(String subjectCode) { this.subjectCode = subjectCode; return this; }
        public Builder subjectName(String subjectName) { this.subjectName = subjectName; return this; }
        public Builder credits(Integer credits) { this.credits = credits; return this; }
        public Builder internalMarks(BigDecimal internalMarks) { this.internalMarks = internalMarks; return this; }
        public Builder assignmentMarks(BigDecimal assignmentMarks) { this.assignmentMarks = assignmentMarks; return this; }
        public Builder practicalMarks(BigDecimal practicalMarks) { this.practicalMarks = practicalMarks; return this; }
        public Builder midtermMarks(BigDecimal midtermMarks) { this.midtermMarks = midtermMarks; return this; }
        public Builder finalExamMarks(BigDecimal finalExamMarks) { this.finalExamMarks = finalExamMarks; return this; }
        public Builder totalMarks(BigDecimal totalMarks) { this.totalMarks = totalMarks; return this; }
        public Builder percentage(BigDecimal percentage) { this.percentage = percentage; return this; }
        public Builder grade(String grade) { this.grade = grade; return this; }
        public Builder gradePoint(BigDecimal gradePoint) { this.gradePoint = gradePoint; return this; }
        public Builder isPassed(Boolean isPassed) { this.isPassed = isPassed; return this; }
        public Builder evaluatedBy(Long evaluatedBy) { this.evaluatedBy = evaluatedBy; return this; }
        public Builder evaluatorName(String evaluatorName) { this.evaluatorName = evaluatorName; return this; }
        public Builder evaluatedAt(LocalDateTime evaluatedAt) { this.evaluatedAt = evaluatedAt; return this; }

        public MarkResponseDTO build() {
            return new MarkResponseDTO(id, studentId, studentName, rollNumber, subjectId, subjectCode, subjectName,
                    credits, internalMarks, assignmentMarks, practicalMarks, midtermMarks, finalExamMarks, totalMarks,
                    percentage, grade, gradePoint, isPassed, evaluatedBy, evaluatorName, evaluatedAt);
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
    public Long getSubjectId() { return subjectId; }
    public void setSubjectId(Long subjectId) { this.subjectId = subjectId; }
    public String getSubjectCode() { return subjectCode; }
    public void setSubjectCode(String subjectCode) { this.subjectCode = subjectCode; }
    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }
    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }
    public BigDecimal getInternalMarks() { return internalMarks; }
    public void setInternalMarks(BigDecimal internalMarks) { this.internalMarks = internalMarks; }
    public BigDecimal getAssignmentMarks() { return assignmentMarks; }
    public void setAssignmentMarks(BigDecimal assignmentMarks) { this.assignmentMarks = assignmentMarks; }
    public BigDecimal getPracticalMarks() { return practicalMarks; }
    public void setPracticalMarks(BigDecimal practicalMarks) { this.practicalMarks = practicalMarks; }
    public BigDecimal getMidtermMarks() { return midtermMarks; }
    public void setMidtermMarks(BigDecimal midtermMarks) { this.midtermMarks = midtermMarks; }
    public BigDecimal getFinalExamMarks() { return finalExamMarks; }
    public void setFinalExamMarks(BigDecimal finalExamMarks) { this.finalExamMarks = finalExamMarks; }
    public BigDecimal getTotalMarks() { return totalMarks; }
    public void setTotalMarks(BigDecimal totalMarks) { this.totalMarks = totalMarks; }
    public BigDecimal getPercentage() { return percentage; }
    public void setPercentage(BigDecimal percentage) { this.percentage = percentage; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public BigDecimal getGradePoint() { return gradePoint; }
    public void setGradePoint(BigDecimal gradePoint) { this.gradePoint = gradePoint; }
    public Boolean getIsPassed() { return isPassed; }
    public void setIsPassed(Boolean isPassed) { this.isPassed = isPassed; }
    public Long getEvaluatedBy() { return evaluatedBy; }
    public void setEvaluatedBy(Long evaluatedBy) { this.evaluatedBy = evaluatedBy; }
    public String getEvaluatorName() { return evaluatorName; }
    public void setEvaluatorName(String evaluatorName) { this.evaluatorName = evaluatorName; }
    public LocalDateTime getEvaluatedAt() { return evaluatedAt; }
    public void setEvaluatedAt(LocalDateTime evaluatedAt) { this.evaluatedAt = evaluatedAt; }
}
