package com.college.gradingsystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "attendance", uniqueConstraints = {
    @UniqueConstraint(name = "uq_student_subject_attendance", columnNames = {"student_id", "subject_id"})
})
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "attendance_id")
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    @Min(0)
    @Column(name = "total_classes", nullable = false)
    private Integer totalClasses = 0;

    @Min(0)
    @Column(name = "attended_classes", nullable = false)
    private Integer attendedClasses = 0;

    @DecimalMin("0.0")
    @DecimalMax("100.0")
    @Column(name = "attendance_percentage", precision = 5, scale = 2, nullable = false)
    private BigDecimal attendancePercentage = BigDecimal.ZERO;

    @UpdateTimestamp
    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;

    public Attendance() {}

    public Attendance(Long id, Student student, Subject subject, Integer totalClasses, Integer attendedClasses, BigDecimal attendancePercentage, LocalDateTime lastUpdated) {
        this.id = id;
        this.student = student;
        this.subject = subject;
        this.totalClasses = totalClasses != null ? totalClasses : 0;
        this.attendedClasses = attendedClasses != null ? attendedClasses : 0;
        this.attendancePercentage = attendancePercentage != null ? attendancePercentage : BigDecimal.ZERO;
        this.lastUpdated = lastUpdated;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private Student student;
        private Subject subject;
        private Integer totalClasses = 0;
        private Integer attendedClasses = 0;
        private BigDecimal attendancePercentage = BigDecimal.ZERO;
        private LocalDateTime lastUpdated;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder student(Student student) { this.student = student; return this; }
        public Builder subject(Subject subject) { this.subject = subject; return this; }
        public Builder totalClasses(Integer totalClasses) { this.totalClasses = totalClasses; return this; }
        public Builder attendedClasses(Integer attendedClasses) { this.attendedClasses = attendedClasses; return this; }
        public Builder attendancePercentage(BigDecimal attendancePercentage) { this.attendancePercentage = attendancePercentage; return this; }
        public Builder lastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; return this; }

        public Attendance build() {
            return new Attendance(id, student, subject, totalClasses, attendedClasses, attendancePercentage, lastUpdated);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }
    public Integer getTotalClasses() { return totalClasses; }
    public void setTotalClasses(Integer totalClasses) { this.totalClasses = totalClasses; }
    public Integer getAttendedClasses() { return attendedClasses; }
    public void setAttendedClasses(Integer attendedClasses) { this.attendedClasses = attendedClasses; }
    public BigDecimal getAttendancePercentage() { return attendancePercentage; }
    public void setAttendancePercentage(BigDecimal attendancePercentage) { this.attendancePercentage = attendancePercentage; }
    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }
}
