package com.college.gradingsystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
import java.time.LocalDate;

public class StudentDTO {
    private Long id;
    private Long userId;

    @NotBlank(message = "Roll number is required")
    private String rollNumber;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    private String phone;
    private String department;

    @Min(1)
    @Max(8)
    private Integer semester;

    private String section;
    private LocalDate dateOfBirth;
    private String address;

    private BigDecimal currentGpa;
    private BigDecimal overallPercentage;
    private BigDecimal attendancePercentage;
    private String riskLevel;
    private BigDecimal predictedScore;
    private String predictedGrade;

    public StudentDTO() {}

    public StudentDTO(Long id, Long userId, String rollNumber, String name, String email, String phone,
                      String department, Integer semester, String section, LocalDate dateOfBirth, String address,
                      BigDecimal currentGpa, BigDecimal overallPercentage, BigDecimal attendancePercentage,
                      String riskLevel, BigDecimal predictedScore, String predictedGrade) {
        this.id = id;
        this.userId = userId;
        this.rollNumber = rollNumber;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.semester = semester;
        this.section = section;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.currentGpa = currentGpa;
        this.overallPercentage = overallPercentage;
        this.attendancePercentage = attendancePercentage;
        this.riskLevel = riskLevel;
        this.predictedScore = predictedScore;
        this.predictedGrade = predictedGrade;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private Long userId;
        private String rollNumber;
        private String name;
        private String email;
        private String phone;
        private String department;
        private Integer semester;
        private String section;
        private LocalDate dateOfBirth;
        private String address;
        private BigDecimal currentGpa;
        private BigDecimal overallPercentage;
        private BigDecimal attendancePercentage;
        private String riskLevel;
        private BigDecimal predictedScore;
        private String predictedGrade;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder userId(Long userId) { this.userId = userId; return this; }
        public Builder rollNumber(String rollNumber) { this.rollNumber = rollNumber; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder phone(String phone) { this.phone = phone; return this; }
        public Builder department(String department) { this.department = department; return this; }
        public Builder semester(Integer semester) { this.semester = semester; return this; }
        public Builder section(String section) { this.section = section; return this; }
        public Builder dateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; return this; }
        public Builder address(String address) { this.address = address; return this; }
        public Builder currentGpa(BigDecimal currentGpa) { this.currentGpa = currentGpa; return this; }
        public Builder overallPercentage(BigDecimal overallPercentage) { this.overallPercentage = overallPercentage; return this; }
        public Builder attendancePercentage(BigDecimal attendancePercentage) { this.attendancePercentage = attendancePercentage; return this; }
        public Builder riskLevel(String riskLevel) { this.riskLevel = riskLevel; return this; }
        public Builder predictedScore(BigDecimal predictedScore) { this.predictedScore = predictedScore; return this; }
        public Builder predictedGrade(String predictedGrade) { this.predictedGrade = predictedGrade; return this; }

        public StudentDTO build() {
            return new StudentDTO(id, userId, rollNumber, name, email, phone, department, semester, section, dateOfBirth, address, currentGpa, overallPercentage, attendancePercentage, riskLevel, predictedScore, predictedGrade);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }
    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public BigDecimal getCurrentGpa() { return currentGpa; }
    public void setCurrentGpa(BigDecimal currentGpa) { this.currentGpa = currentGpa; }
    public BigDecimal getOverallPercentage() { return overallPercentage; }
    public void setOverallPercentage(BigDecimal overallPercentage) { this.overallPercentage = overallPercentage; }
    public BigDecimal getAttendancePercentage() { return attendancePercentage; }
    public void setAttendancePercentage(BigDecimal attendancePercentage) { this.attendancePercentage = attendancePercentage; }
    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }
    public BigDecimal getPredictedScore() { return predictedScore; }
    public void setPredictedScore(BigDecimal predictedScore) { this.predictedScore = predictedScore; }
    public String getPredictedGrade() { return predictedGrade; }
    public void setPredictedGrade(String predictedGrade) { this.predictedGrade = predictedGrade; }
}
