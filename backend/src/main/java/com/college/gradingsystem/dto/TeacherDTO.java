package com.college.gradingsystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

public class TeacherDTO {
    private Long id;
    private Long userId;

    @NotBlank(message = "Employee code is required")
    private String employeeCode;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    private String phone;
    private String department;
    private String designation;
    private List<SubjectDTO> assignedSubjects;

    public TeacherDTO() {}

    public TeacherDTO(Long id, Long userId, String employeeCode, String name, String email, String phone,
                      String department, String designation, List<SubjectDTO> assignedSubjects) {
        this.id = id;
        this.userId = userId;
        this.employeeCode = employeeCode;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.designation = designation;
        this.assignedSubjects = assignedSubjects;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private Long userId;
        private String employeeCode;
        private String name;
        private String email;
        private String phone;
        private String department;
        private String designation;
        private List<SubjectDTO> assignedSubjects;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder userId(Long userId) { this.userId = userId; return this; }
        public Builder employeeCode(String employeeCode) { this.employeeCode = employeeCode; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder phone(String phone) { this.phone = phone; return this; }
        public Builder department(String department) { this.department = department; return this; }
        public Builder designation(String designation) { this.designation = designation; return this; }
        public Builder assignedSubjects(List<SubjectDTO> assignedSubjects) { this.assignedSubjects = assignedSubjects; return this; }

        public TeacherDTO build() {
            return new TeacherDTO(id, userId, employeeCode, name, email, phone, department, designation, assignedSubjects);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getEmployeeCode() { return employeeCode; }
    public void setEmployeeCode(String employeeCode) { this.employeeCode = employeeCode; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }
    public List<SubjectDTO> getAssignedSubjects() { return assignedSubjects; }
    public void setAssignedSubjects(List<SubjectDTO> assignedSubjects) { this.assignedSubjects = assignedSubjects; }
}
