package com.college.gradingsystem.dto;

import com.college.gradingsystem.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class RegisterRequest {
    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    @NotBlank(message = "Full Name is required")
    private String fullName;

    @NotNull(message = "Role is required")
    private Role role;

    private String rollNumber;
    private String department;
    private Integer semester;
    private String section;
    private String phone;
    private LocalDate dateOfBirth;
    private String employeeCode;
    private String designation;

    public RegisterRequest() {}

    public RegisterRequest(String username, String email, String password, String fullName, Role role,
                           String rollNumber, String department, Integer semester, String section,
                           String phone, LocalDate dateOfBirth, String employeeCode, String designation) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
        this.rollNumber = rollNumber;
        this.department = department;
        this.semester = semester;
        this.section = section;
        this.phone = phone;
        this.dateOfBirth = dateOfBirth;
        this.employeeCode = employeeCode;
        this.designation = designation;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String username;
        private String email;
        private String password;
        private String fullName;
        private Role role;
        private String rollNumber;
        private String department;
        private Integer semester;
        private String section;
        private String phone;
        private LocalDate dateOfBirth;
        private String employeeCode;
        private String designation;

        public Builder username(String username) { this.username = username; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder password(String password) { this.password = password; return this; }
        public Builder fullName(String fullName) { this.fullName = fullName; return this; }
        public Builder role(Role role) { this.role = role; return this; }
        public Builder rollNumber(String rollNumber) { this.rollNumber = rollNumber; return this; }
        public Builder department(String department) { this.department = department; return this; }
        public Builder semester(Integer semester) { this.semester = semester; return this; }
        public Builder section(String section) { this.section = section; return this; }
        public Builder phone(String phone) { this.phone = phone; return this; }
        public Builder dateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; return this; }
        public Builder employeeCode(String employeeCode) { this.employeeCode = employeeCode; return this; }
        public Builder designation(String designation) { this.designation = designation; return this; }

        public RegisterRequest build() {
            return new RegisterRequest(username, email, password, fullName, role, rollNumber, department, semester, section, phone, dateOfBirth, employeeCode, designation);
        }
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }
    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getEmployeeCode() { return employeeCode; }
    public void setEmployeeCode(String employeeCode) { this.employeeCode = employeeCode; }
    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }
}
