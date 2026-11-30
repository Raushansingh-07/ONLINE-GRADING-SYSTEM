package com.college.gradingsystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "marks", uniqueConstraints = {
    @UniqueConstraint(name = "uq_student_subject_marks", columnNames = {"student_id", "subject_id"})
})
public class Mark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mark_id")
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    @DecimalMin("0.0")
    @Column(name = "internal_marks", precision = 5, scale = 2, nullable = false)
    private BigDecimal internalMarks = BigDecimal.ZERO;

    @DecimalMin("0.0")
    @Column(name = "assignment_marks", precision = 5, scale = 2, nullable = false)
    private BigDecimal assignmentMarks = BigDecimal.ZERO;

    @DecimalMin("0.0")
    @Column(name = "practical_marks", precision = 5, scale = 2, nullable = false)
    private BigDecimal practicalMarks = BigDecimal.ZERO;

    @DecimalMin("0.0")
    @Column(name = "midterm_marks", precision = 5, scale = 2, nullable = false)
    private BigDecimal midtermMarks = BigDecimal.ZERO;

    @DecimalMin("0.0")
    @Column(name = "final_exam_marks", precision = 5, scale = 2, nullable = false)
    private BigDecimal finalExamMarks = BigDecimal.ZERO;

    @Column(name = "total_marks", precision = 5, scale = 2, nullable = false)
    private BigDecimal totalMarks = BigDecimal.ZERO;

    @Column(precision = 5, scale = 2, nullable = false)
    private BigDecimal percentage = BigDecimal.ZERO;

    @Column(nullable = false, length = 5)
    private String grade = "F";

    @Column(name = "grade_point", precision = 4, scale = 2, nullable = false)
    private BigDecimal gradePoint = BigDecimal.ZERO;

    @Column(name = "is_passed", nullable = false)
    private Boolean isPassed = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evaluated_by")
    private Teacher evaluatedBy;

    @UpdateTimestamp
    @Column(name = "evaluated_at")
    private LocalDateTime evaluatedAt;

    public Mark() {}

    public Mark(Long id, Student student, Subject subject, BigDecimal internalMarks, BigDecimal assignmentMarks,
                BigDecimal practicalMarks, BigDecimal midtermMarks, BigDecimal finalExamMarks, BigDecimal totalMarks,
                BigDecimal percentage, String grade, BigDecimal gradePoint, Boolean isPassed, Teacher evaluatedBy,
                LocalDateTime evaluatedAt) {
        this.id = id;
        this.student = student;
        this.subject = subject;
        this.internalMarks = internalMarks != null ? internalMarks : BigDecimal.ZERO;
        this.assignmentMarks = assignmentMarks != null ? assignmentMarks : BigDecimal.ZERO;
        this.practicalMarks = practicalMarks != null ? practicalMarks : BigDecimal.ZERO;
        this.midtermMarks = midtermMarks != null ? midtermMarks : BigDecimal.ZERO;
        this.finalExamMarks = finalExamMarks != null ? finalExamMarks : BigDecimal.ZERO;
        this.totalMarks = totalMarks != null ? totalMarks : BigDecimal.ZERO;
        this.percentage = percentage != null ? percentage : BigDecimal.ZERO;
        this.grade = grade != null ? grade : "F";
        this.gradePoint = gradePoint != null ? gradePoint : BigDecimal.ZERO;
        this.isPassed = isPassed != null ? isPassed : false;
        this.evaluatedBy = evaluatedBy;
        this.evaluatedAt = evaluatedAt;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private Student student;
        private Subject subject;
        private BigDecimal internalMarks = BigDecimal.ZERO;
        private BigDecimal assignmentMarks = BigDecimal.ZERO;
        private BigDecimal practicalMarks = BigDecimal.ZERO;
        private BigDecimal midtermMarks = BigDecimal.ZERO;
        private BigDecimal finalExamMarks = BigDecimal.ZERO;
        private BigDecimal totalMarks = BigDecimal.ZERO;
        private BigDecimal percentage = BigDecimal.ZERO;
        private String grade = "F";
        private BigDecimal gradePoint = BigDecimal.ZERO;
        private Boolean isPassed = false;
        private Teacher evaluatedBy;
        private LocalDateTime evaluatedAt;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder student(Student student) { this.student = student; return this; }
        public Builder subject(Subject subject) { this.subject = subject; return this; }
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
        public Builder evaluatedBy(Teacher evaluatedBy) { this.evaluatedBy = evaluatedBy; return this; }
        public Builder evaluatedAt(LocalDateTime evaluatedAt) { this.evaluatedAt = evaluatedAt; return this; }

        public Mark build() {
            return new Mark(id, student, subject, internalMarks, assignmentMarks, practicalMarks, midtermMarks,
                    finalExamMarks, totalMarks, percentage, grade, gradePoint, isPassed, evaluatedBy, evaluatedAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }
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
    public Teacher getEvaluatedBy() { return evaluatedBy; }
    public void setEvaluatedBy(Teacher evaluatedBy) { this.evaluatedBy = evaluatedBy; }
    public LocalDateTime getEvaluatedAt() { return evaluatedAt; }
    public void setEvaluatedAt(LocalDateTime evaluatedAt) { this.evaluatedAt = evaluatedAt; }
}
