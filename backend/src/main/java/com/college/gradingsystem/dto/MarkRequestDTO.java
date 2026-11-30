package com.college.gradingsystem.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class MarkRequestDTO {
    private Long markId;

    @NotNull(message = "Student ID is required")
    private Long studentId;

    @NotNull(message = "Subject ID is required")
    private Long subjectId;

    @DecimalMin(value = "0.0", message = "Internal marks cannot be negative")
    @DecimalMax(value = "20.0", message = "Internal marks cannot exceed 20")
    private BigDecimal internalMarks;

    @DecimalMin(value = "0.0", message = "Assignment marks cannot be negative")
    @DecimalMax(value = "10.0", message = "Assignment marks cannot exceed 10")
    private BigDecimal assignmentMarks;

    @DecimalMin(value = "0.0", message = "Practical marks cannot be negative")
    @DecimalMax(value = "20.0", message = "Practical marks cannot exceed 20")
    private BigDecimal practicalMarks;

    @DecimalMin(value = "0.0", message = "Midterm marks cannot be negative")
    @DecimalMax(value = "20.0", message = "Midterm marks cannot exceed 20")
    private BigDecimal midtermMarks;

    @DecimalMin(value = "0.0", message = "Final exam marks cannot be negative")
    @DecimalMax(value = "30.0", message = "Final exam marks cannot exceed 30")
    private BigDecimal finalExamMarks;

    public MarkRequestDTO() {}

    public MarkRequestDTO(Long markId, Long studentId, Long subjectId, BigDecimal internalMarks,
                          BigDecimal assignmentMarks, BigDecimal practicalMarks, BigDecimal midtermMarks,
                          BigDecimal finalExamMarks) {
        this.markId = markId;
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.internalMarks = internalMarks;
        this.assignmentMarks = assignmentMarks;
        this.practicalMarks = practicalMarks;
        this.midtermMarks = midtermMarks;
        this.finalExamMarks = finalExamMarks;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long markId;
        private Long studentId;
        private Long subjectId;
        private BigDecimal internalMarks;
        private BigDecimal assignmentMarks;
        private BigDecimal practicalMarks;
        private BigDecimal midtermMarks;
        private BigDecimal finalExamMarks;

        public Builder markId(Long markId) { this.markId = markId; return this; }
        public Builder studentId(Long studentId) { this.studentId = studentId; return this; }
        public Builder subjectId(Long subjectId) { this.subjectId = subjectId; return this; }
        public Builder internalMarks(BigDecimal internalMarks) { this.internalMarks = internalMarks; return this; }
        public Builder assignmentMarks(BigDecimal assignmentMarks) { this.assignmentMarks = assignmentMarks; return this; }
        public Builder practicalMarks(BigDecimal practicalMarks) { this.practicalMarks = practicalMarks; return this; }
        public Builder midtermMarks(BigDecimal midtermMarks) { this.midtermMarks = midtermMarks; return this; }
        public Builder finalExamMarks(BigDecimal finalExamMarks) { this.finalExamMarks = finalExamMarks; return this; }

        public MarkRequestDTO build() {
            return new MarkRequestDTO(markId, studentId, subjectId, internalMarks, assignmentMarks, practicalMarks, midtermMarks, finalExamMarks);
        }
    }

    public Long getMarkId() { return markId; }
    public void setMarkId(Long markId) { this.markId = markId; }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public Long getSubjectId() { return subjectId; }
    public void setSubjectId(Long subjectId) { this.subjectId = subjectId; }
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
}
