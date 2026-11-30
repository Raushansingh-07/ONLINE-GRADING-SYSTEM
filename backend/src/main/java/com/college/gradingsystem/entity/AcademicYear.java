package com.college.gradingsystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "academic_years")
public class AcademicYear {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "academic_year_id")
    private Long id;

    @NotBlank
    @Column(name = "year_code", nullable = false, unique = true, length = 20)
    private String yearCode;

    @Min(1)
    @Max(8)
    @Column(nullable = false)
    private Integer semester;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AcademicStatus status = AcademicStatus.ACTIVE;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public enum AcademicStatus {
        UPCOMING,
        ACTIVE,
        COMPLETED
    }

    public AcademicYear() {}

    public AcademicYear(Long id, String yearCode, Integer semester, AcademicStatus status, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.yearCode = yearCode;
        this.semester = semester;
        this.status = status != null ? status : AcademicStatus.ACTIVE;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String yearCode;
        private Integer semester;
        private AcademicStatus status = AcademicStatus.ACTIVE;
        private LocalDate startDate;
        private LocalDate endDate;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder yearCode(String yearCode) { this.yearCode = yearCode; return this; }
        public Builder semester(Integer semester) { this.semester = semester; return this; }
        public Builder status(AcademicStatus status) { this.status = status; return this; }
        public Builder startDate(LocalDate startDate) { this.startDate = startDate; return this; }
        public Builder endDate(LocalDate endDate) { this.endDate = endDate; return this; }

        public AcademicYear build() {
            return new AcademicYear(id, yearCode, semester, status, startDate, endDate);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getYearCode() { return yearCode; }
    public void setYearCode(String yearCode) { this.yearCode = yearCode; }
    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }
    public AcademicStatus getStatus() { return status; }
    public void setStatus(AcademicStatus status) { this.status = status; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
