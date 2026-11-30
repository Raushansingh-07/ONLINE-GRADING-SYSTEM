package com.college.gradingsystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "subjects")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "subject_id")
    private Long id;

    @NotBlank
    @Column(name = "subject_code", nullable = false, unique = true, length = 20)
    private String subjectCode;

    @NotBlank
    @Column(name = "subject_name", nullable = false, length = 100)
    private String subjectName;

    @Min(1)
    @Max(6)
    @Column(nullable = false)
    private Integer credits = 3;

    @Min(1)
    @Max(8)
    @Column(nullable = false)
    private Integer semester = 1;

    @Column(nullable = false, length = 50)
    private String department = "Computer Science";

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    @Column(name = "max_internal_marks", precision = 5, scale = 2, nullable = false)
    private BigDecimal maxInternalMarks = BigDecimal.valueOf(20.00);

    @Column(name = "max_assignment_marks", precision = 5, scale = 2, nullable = false)
    private BigDecimal maxAssignmentMarks = BigDecimal.valueOf(10.00);

    @Column(name = "max_practical_marks", precision = 5, scale = 2, nullable = false)
    private BigDecimal maxPracticalMarks = BigDecimal.valueOf(20.00);

    @Column(name = "max_midterm_marks", precision = 5, scale = 2, nullable = false)
    private BigDecimal maxMidtermMarks = BigDecimal.valueOf(20.00);

    @Column(name = "max_final_exam_marks", precision = 5, scale = 2, nullable = false)
    private BigDecimal maxFinalExamMarks = BigDecimal.valueOf(30.00);

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public Subject() {}

    public Subject(Long id, String subjectCode, String subjectName, Integer credits, Integer semester,
                   String department, Teacher teacher, BigDecimal maxInternalMarks, BigDecimal maxAssignmentMarks,
                   BigDecimal maxPracticalMarks, BigDecimal maxMidtermMarks, BigDecimal maxFinalExamMarks) {
        this.id = id;
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.credits = credits != null ? credits : 3;
        this.semester = semester != null ? semester : 1;
        this.department = department != null ? department : "Computer Science";
        this.teacher = teacher;
        this.maxInternalMarks = maxInternalMarks != null ? maxInternalMarks : BigDecimal.valueOf(20.00);
        this.maxAssignmentMarks = maxAssignmentMarks != null ? maxAssignmentMarks : BigDecimal.valueOf(10.00);
        this.maxPracticalMarks = maxPracticalMarks != null ? maxPracticalMarks : BigDecimal.valueOf(20.00);
        this.maxMidtermMarks = maxMidtermMarks != null ? maxMidtermMarks : BigDecimal.valueOf(20.00);
        this.maxFinalExamMarks = maxFinalExamMarks != null ? maxFinalExamMarks : BigDecimal.valueOf(30.00);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private String subjectCode;
        private String subjectName;
        private Integer credits = 3;
        private Integer semester = 1;
        private String department = "Computer Science";
        private Teacher teacher;
        private BigDecimal maxInternalMarks = BigDecimal.valueOf(20.00);
        private BigDecimal maxAssignmentMarks = BigDecimal.valueOf(10.00);
        private BigDecimal maxPracticalMarks = BigDecimal.valueOf(20.00);
        private BigDecimal maxMidtermMarks = BigDecimal.valueOf(20.00);
        private BigDecimal maxFinalExamMarks = BigDecimal.valueOf(30.00);

        public Builder id(Long id) { this.id = id; return this; }
        public Builder subjectCode(String subjectCode) { this.subjectCode = subjectCode; return this; }
        public Builder subjectName(String subjectName) { this.subjectName = subjectName; return this; }
        public Builder credits(Integer credits) { this.credits = credits; return this; }
        public Builder semester(Integer semester) { this.semester = semester; return this; }
        public Builder department(String department) { this.department = department; return this; }
        public Builder teacher(Teacher teacher) { this.teacher = teacher; return this; }
        public Builder maxInternalMarks(BigDecimal maxInternalMarks) { this.maxInternalMarks = maxInternalMarks; return this; }
        public Builder maxAssignmentMarks(BigDecimal maxAssignmentMarks) { this.maxAssignmentMarks = maxAssignmentMarks; return this; }
        public Builder maxPracticalMarks(BigDecimal maxPracticalMarks) { this.maxPracticalMarks = maxPracticalMarks; return this; }
        public Builder maxMidtermMarks(BigDecimal maxMidtermMarks) { this.maxMidtermMarks = maxMidtermMarks; return this; }
        public Builder maxFinalExamMarks(BigDecimal maxFinalExamMarks) { this.maxFinalExamMarks = maxFinalExamMarks; return this; }

        public Subject build() {
            return new Subject(id, subjectCode, subjectName, credits, semester, department, teacher,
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
    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }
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
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
