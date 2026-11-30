package com.college.gradingsystem.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "performance", uniqueConstraints = {
    @UniqueConstraint(name = "uq_student_semester_perf", columnNames = {"student_id", "semester"})
})
public class Performance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "performance_id")
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @Column(nullable = false)
    private Integer semester;

    @Column(name = "total_marks", precision = 7, scale = 2, nullable = false)
    private BigDecimal totalMarks = BigDecimal.ZERO;

    @Column(name = "max_marks", precision = 7, scale = 2, nullable = false)
    private BigDecimal maxMarks = BigDecimal.ZERO;

    @Column(precision = 5, scale = 2, nullable = false)
    private BigDecimal percentage = BigDecimal.ZERO;

    @Column(precision = 4, scale = 2, nullable = false)
    private BigDecimal gpa = BigDecimal.ZERO;

    @Column(name = "passed_subjects", nullable = false)
    private Integer passedSubjects = 0;

    @Column(name = "failed_subjects", nullable = false)
    private Integer failedSubjects = 0;

    @Column(name = "class_rank")
    private Integer classRank;

    @Enumerated(EnumType.STRING)
    @Column(name = "performance_status", nullable = false, length = 30)
    private PerformanceStatus performanceStatus = PerformanceStatus.AVERAGE;

    @UpdateTimestamp
    @Column(name = "last_calculated")
    private LocalDateTime lastCalculated;

    public enum PerformanceStatus {
        OUTSTANDING,
        EXCELLENT,
        GOOD,
        AVERAGE,
        NEEDS_IMPROVEMENT,
        AT_RISK
    }

    public Performance() {}

    public Performance(Long id, Student student, Integer semester, BigDecimal totalMarks, BigDecimal maxMarks,
                       BigDecimal percentage, BigDecimal gpa, Integer passedSubjects, Integer failedSubjects,
                       Integer classRank, PerformanceStatus performanceStatus, LocalDateTime lastCalculated) {
        this.id = id;
        this.student = student;
        this.semester = semester;
        this.totalMarks = totalMarks != null ? totalMarks : BigDecimal.ZERO;
        this.maxMarks = maxMarks != null ? maxMarks : BigDecimal.ZERO;
        this.percentage = percentage != null ? percentage : BigDecimal.ZERO;
        this.gpa = gpa != null ? gpa : BigDecimal.ZERO;
        this.passedSubjects = passedSubjects != null ? passedSubjects : 0;
        this.failedSubjects = failedSubjects != null ? failedSubjects : 0;
        this.classRank = classRank;
        this.performanceStatus = performanceStatus != null ? performanceStatus : PerformanceStatus.AVERAGE;
        this.lastCalculated = lastCalculated;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private Student student;
        private Integer semester;
        private BigDecimal totalMarks = BigDecimal.ZERO;
        private BigDecimal maxMarks = BigDecimal.ZERO;
        private BigDecimal percentage = BigDecimal.ZERO;
        private BigDecimal gpa = BigDecimal.ZERO;
        private Integer passedSubjects = 0;
        private Integer failedSubjects = 0;
        private Integer classRank;
        private PerformanceStatus performanceStatus = PerformanceStatus.AVERAGE;
        private LocalDateTime lastCalculated;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder student(Student student) { this.student = student; return this; }
        public Builder semester(Integer semester) { this.semester = semester; return this; }
        public Builder totalMarks(BigDecimal totalMarks) { this.totalMarks = totalMarks; return this; }
        public Builder maxMarks(BigDecimal maxMarks) { this.maxMarks = maxMarks; return this; }
        public Builder percentage(BigDecimal percentage) { this.percentage = percentage; return this; }
        public Builder gpa(BigDecimal gpa) { this.gpa = gpa; return this; }
        public Builder passedSubjects(Integer passedSubjects) { this.passedSubjects = passedSubjects; return this; }
        public Builder failedSubjects(Integer failedSubjects) { this.failedSubjects = failedSubjects; return this; }
        public Builder classRank(Integer classRank) { this.classRank = classRank; return this; }
        public Builder performanceStatus(PerformanceStatus performanceStatus) { this.performanceStatus = performanceStatus; return this; }
        public Builder lastCalculated(LocalDateTime lastCalculated) { this.lastCalculated = lastCalculated; return this; }

        public Performance build() {
            return new Performance(id, student, semester, totalMarks, maxMarks, percentage, gpa,
                    passedSubjects, failedSubjects, classRank, performanceStatus, lastCalculated);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }
    public BigDecimal getTotalMarks() { return totalMarks; }
    public void setTotalMarks(BigDecimal totalMarks) { this.totalMarks = totalMarks; }
    public BigDecimal getMaxMarks() { return maxMarks; }
    public void setMaxMarks(BigDecimal maxMarks) { this.maxMarks = maxMarks; }
    public BigDecimal getPercentage() { return percentage; }
    public void setPercentage(BigDecimal percentage) { this.percentage = percentage; }
    public BigDecimal getGpa() { return gpa; }
    public void setGpa(BigDecimal gpa) { this.gpa = gpa; }
    public Integer getPassedSubjects() { return passedSubjects; }
    public void setPassedSubjects(Integer passedSubjects) { this.passedSubjects = passedSubjects; }
    public Integer getFailedSubjects() { return failedSubjects; }
    public void setFailedSubjects(Integer failedSubjects) { this.failedSubjects = failedSubjects; }
    public Integer getClassRank() { return classRank; }
    public void setClassRank(Integer classRank) { this.classRank = classRank; }
    public PerformanceStatus getPerformanceStatus() { return performanceStatus; }
    public void setPerformanceStatus(PerformanceStatus performanceStatus) { this.performanceStatus = performanceStatus; }
    public LocalDateTime getLastCalculated() { return lastCalculated; }
    public void setLastCalculated(LocalDateTime lastCalculated) { this.lastCalculated = lastCalculated; }
}
