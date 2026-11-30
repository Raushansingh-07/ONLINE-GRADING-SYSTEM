package com.college.gradingsystem.dto;

import com.college.gradingsystem.entity.Performance;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class PerformanceDTO {
    private Long id;
    private Long studentId;
    private String studentName;
    private String rollNumber;
    private String department;
    private Integer semester;
    private BigDecimal totalMarks;
    private BigDecimal maxMarks;
    private BigDecimal percentage;
    private BigDecimal gpa;
    private Integer passedSubjects;
    private Integer failedSubjects;
    private Integer classRank;
    private Performance.PerformanceStatus performanceStatus;
    private LocalDateTime lastCalculated;
    private List<MarkResponseDTO> marks;

    public PerformanceDTO() {}

    public PerformanceDTO(Long id, Long studentId, String studentName, String rollNumber, String department,
                          Integer semester, BigDecimal totalMarks, BigDecimal maxMarks, BigDecimal percentage,
                          BigDecimal gpa, Integer passedSubjects, Integer failedSubjects, Integer classRank,
                          Performance.PerformanceStatus performanceStatus, LocalDateTime lastCalculated,
                          List<MarkResponseDTO> marks) {
        this.id = id;
        this.studentId = studentId;
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.department = department;
        this.semester = semester;
        this.totalMarks = totalMarks;
        this.maxMarks = maxMarks;
        this.percentage = percentage;
        this.gpa = gpa;
        this.passedSubjects = passedSubjects;
        this.failedSubjects = failedSubjects;
        this.classRank = classRank;
        this.performanceStatus = performanceStatus;
        this.lastCalculated = lastCalculated;
        this.marks = marks;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private Long studentId;
        private String studentName;
        private String rollNumber;
        private String department;
        private Integer semester;
        private BigDecimal totalMarks;
        private BigDecimal maxMarks;
        private BigDecimal percentage;
        private BigDecimal gpa;
        private Integer passedSubjects;
        private Integer failedSubjects;
        private Integer classRank;
        private Performance.PerformanceStatus performanceStatus;
        private LocalDateTime lastCalculated;
        private List<MarkResponseDTO> marks;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder studentId(Long studentId) { this.studentId = studentId; return this; }
        public Builder studentName(String studentName) { this.studentName = studentName; return this; }
        public Builder rollNumber(String rollNumber) { this.rollNumber = rollNumber; return this; }
        public Builder department(String department) { this.department = department; return this; }
        public Builder semester(Integer semester) { this.semester = semester; return this; }
        public Builder totalMarks(BigDecimal totalMarks) { this.totalMarks = totalMarks; return this; }
        public Builder maxMarks(BigDecimal maxMarks) { this.maxMarks = maxMarks; return this; }
        public Builder percentage(BigDecimal percentage) { this.percentage = percentage; return this; }
        public Builder gpa(BigDecimal gpa) { this.gpa = gpa; return this; }
        public Builder passedSubjects(Integer passedSubjects) { this.passedSubjects = passedSubjects; return this; }
        public Builder failedSubjects(Integer failedSubjects) { this.failedSubjects = failedSubjects; return this; }
        public Builder classRank(Integer classRank) { this.classRank = classRank; return this; }
        public Builder performanceStatus(Performance.PerformanceStatus performanceStatus) { this.performanceStatus = performanceStatus; return this; }
        public Builder lastCalculated(LocalDateTime lastCalculated) { this.lastCalculated = lastCalculated; return this; }
        public Builder marks(List<MarkResponseDTO> marks) { this.marks = marks; return this; }

        public PerformanceDTO build() {
            return new PerformanceDTO(id, studentId, studentName, rollNumber, department, semester, totalMarks, maxMarks, percentage, gpa, passedSubjects, failedSubjects, classRank, performanceStatus, lastCalculated, marks);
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
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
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
    public Performance.PerformanceStatus getPerformanceStatus() { return performanceStatus; }
    public void setPerformanceStatus(Performance.PerformanceStatus performanceStatus) { this.performanceStatus = performanceStatus; }
    public LocalDateTime getLastCalculated() { return lastCalculated; }
    public void setLastCalculated(LocalDateTime lastCalculated) { this.lastCalculated = lastCalculated; }
    public List<MarkResponseDTO> getMarks() { return marks; }
    public void setMarks(List<MarkResponseDTO> marks) { this.marks = marks; }
}
