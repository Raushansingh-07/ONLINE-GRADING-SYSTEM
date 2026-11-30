package com.college.gradingsystem.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

public class SubjectDTO {
    private Long id;

    @NotBlank(message = "Subject code is required")
    private String subjectCode;

    @NotBlank(message = "Subject name is required")
    private String subjectName;

    @Min(1)
    @Max(6)
    private Integer credits;

    @Min(1)
    @Max(8)
    private Integer semester;

    private String department;
    private Long teacherId;
    private String teacherName;

    private BigDecimal maxInternalMarks;
    private BigDecimal maxAssignmentMarks;
    private BigDecimal maxPracticalMarks;
    private BigDecimal maxMidtermMarks;
    private BigDecimal maxFinalExamMarks;

    public SubjectDTO() {}

    public SubjectDTO(Long id, String subjectCode, String subjectName, Integer credits, Integer semester,
                      String department, Long teacherId, String teacherName, BigDecimal maxInternalMarks,
                      BigDecimal maxAssignmentMarks, BigDecimal maxPracticalMarks, BigDecimal maxMidtermMarks,
                      BigDecimal maxFinalExamMarks) {
        this.id = id;
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.credits = credits;
        this.semester = semester;
        this.department = department;
        this.teacherId = teacherId;
        this.teacherName = teacherName;
        this.maxInternalMarks = maxInternalMarks;
        this.maxAssignmentMarks = maxAssignmentMarks;
        this.maxPracticalMarks = maxPracticalMarks;
        this.maxMidtermMarks = maxMidtermMarks;
        this.maxFinalExamMarks = maxFinalExamMarks;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String subjectCode;
        private String subjectName;
        private Integer credits;
        private Integer semester;
        private String department;
        private Long teacherId;
        private String teacherName;
        private BigDecimal maxInternalMarks;
        private BigDecimal maxAssignmentMarks;
        private BigDecimal maxPracticalMarks;
        private BigDecimal maxMidtermMarks;
        private BigDecimal maxFinalExamMarks;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder subjectCode(String subjectCode) { this.subjectCode = subjectCode; return this; }
        public Builder subjectName(String subjectName) { this.subjectName = subjectName; return this; }
        public Builder credits(Integer credits) { this.credits = credits; return this; }
        public Builder semester(Integer semester) { this.semester = semester; return this; }
        public Builder department(String department) { this.department = department; return this; }
        public Builder teacherId(Long teacherId) { this.teacherId = teacherId; return this; }
        public Builder teacherName(String teacherName) { this.teacherName = teacherName; return this; }
        public Builder maxInternalMarks(BigDecimal maxInternalMarks) { this.maxInternalMarks = maxInternalMarks; return this; }
        public Builder maxAssignmentMarks(BigDecimal maxAssignmentMarks) { this.maxAssignmentMarks = maxAssignmentMarks; return this; }
        public Builder maxPracticalMarks(BigDecimal maxPracticalMarks) { this.maxPracticalMarks = maxPracticalMarks; return this; }
        public Builder maxMidtermMarks(BigDecimal maxMidtermMarks) { this.maxMidtermMarks = maxMidtermMarks; return this; }
        public Builder maxFinalExamMarks(BigDecimal maxFinalExamMarks) { this.maxFinalExamMarks = maxFinalExamMarks; return this; }

        public SubjectDTO build() {
            return new SubjectDTO(id, subjectCode, subjectName, credits, semester, department, teacherId, teacherName,
                    maxInternalMarks, maxAssignmentMarks, maxPracticalMarks, maxMidtermMarks, maxFinalExamMarks);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSubjectCode() { return subjectCode; }
    public void setSubjectCode(String subjectCode) { this.subjectCode = subjectCode; }
    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }
    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }
    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public Long getTeacherId() { return teacherId; }
    public void setTeacherId(Long teacherId) { this.teacherId = teacherId; }
    public String getTeacherName() { return teacherName; }
    public void setTeacherName(String teacherName) { this.teacherName = teacherName; }
    public BigDecimal getMaxInternalMarks() { return maxInternalMarks; }
    public void setMaxInternalMarks(BigDecimal maxInternalMarks) { this.maxInternalMarks = maxInternalMarks; }
    public BigDecimal getMaxAssignmentMarks() { return maxAssignmentMarks; }
    public void setMaxAssignmentMarks(BigDecimal maxAssignmentMarks) { this.maxAssignmentMarks = maxAssignmentMarks; }
    public BigDecimal getMaxPracticalMarks() { return maxPracticalMarks; }
    public void setMaxPracticalMarks(BigDecimal maxPracticalMarks) { this.maxPracticalMarks = maxPracticalMarks; }
    public BigDecimal getMaxMidtermMarks() { return maxMidtermMarks; }
    public void setMaxMidtermMarks(BigDecimal maxMidtermMarks) { this.maxMidtermMarks = maxMidtermMarks; }
    public BigDecimal getMaxFinalExamMarks() { return maxFinalExamMarks; }
    public void setMaxFinalExamMarks(BigDecimal maxFinalExamMarks) { this.maxFinalExamMarks = maxFinalExamMarks; }
}
