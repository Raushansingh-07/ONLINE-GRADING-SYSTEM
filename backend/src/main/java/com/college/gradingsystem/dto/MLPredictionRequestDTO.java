package com.college.gradingsystem.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.util.List;

public class MLPredictionRequestDTO {
    @JsonProperty("student_id")
    private Long studentId;

    @JsonProperty("student_name")
    private String studentName;

    @JsonProperty("roll_number")
    private String rollNumber;

    @JsonProperty("previous_percentage")
    private BigDecimal previousPercentage;

    @JsonProperty("previous_gpa")
    private BigDecimal previousGpa;

    @JsonProperty("internal_marks")
    private BigDecimal internalMarks;

    @JsonProperty("assignment_marks")
    private BigDecimal assignmentMarks;

    @JsonProperty("practical_marks")
    private BigDecimal practicalMarks;

    @JsonProperty("midterm_marks")
    private BigDecimal midtermMarks;

    @JsonProperty("attendance_percentage")
    private BigDecimal attendancePercentage;

    @JsonProperty("study_hours_weekly")
    private BigDecimal studyHoursWeekly;

    @JsonProperty("failed_subjects")
    private Integer failedSubjects;

    @JsonProperty("completed_credits")
    private Integer completedCredits;

    @JsonProperty("subject_breakdowns")
    private List<SubjectBreakdownDTO> subjectBreakdowns;

    public MLPredictionRequestDTO() {}

    public MLPredictionRequestDTO(Long studentId, String studentName, String rollNumber, BigDecimal previousPercentage,
                                  BigDecimal previousGpa, BigDecimal internalMarks, BigDecimal assignmentMarks,
                                  BigDecimal practicalMarks, BigDecimal midtermMarks, BigDecimal attendancePercentage,
                                  BigDecimal studyHoursWeekly, Integer failedSubjects, Integer completedCredits,
                                  List<SubjectBreakdownDTO> subjectBreakdowns) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.previousPercentage = previousPercentage;
        this.previousGpa = previousGpa;
        this.internalMarks = internalMarks;
        this.assignmentMarks = assignmentMarks;
        this.practicalMarks = practicalMarks;
        this.midtermMarks = midtermMarks;
        this.attendancePercentage = attendancePercentage;
        this.studyHoursWeekly = studyHoursWeekly;
        this.failedSubjects = failedSubjects;
        this.completedCredits = completedCredits;
        this.subjectBreakdowns = subjectBreakdowns;
    }

    public static class SubjectBreakdownDTO {
        @JsonProperty("subject_id")
        private Long subjectId;

        @JsonProperty("subject_name")
        private String subjectName;

        @JsonProperty("total_marks")
        private BigDecimal totalMarks;

        @JsonProperty("grade")
        private String grade;

        public SubjectBreakdownDTO() {}

        public SubjectBreakdownDTO(Long subjectId, String subjectName, BigDecimal totalMarks, String grade) {
            this.subjectId = subjectId;
            this.subjectName = subjectName;
            this.totalMarks = totalMarks;
            this.grade = grade;
        }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private Long subjectId;
            private String subjectName;
            private BigDecimal totalMarks;
            private String grade;

            public Builder subjectId(Long subjectId) { this.subjectId = subjectId; return this; }
            public Builder subjectName(String subjectName) { this.subjectName = subjectName; return this; }
            public Builder totalMarks(BigDecimal totalMarks) { this.totalMarks = totalMarks; return this; }
            public Builder grade(String grade) { this.grade = grade; return this; }
            public SubjectBreakdownDTO build() { return new SubjectBreakdownDTO(subjectId, subjectName, totalMarks, grade); }
        }

        public Long getSubjectId() { return subjectId; }
        public void setSubjectId(Long subjectId) { this.subjectId = subjectId; }
        public String getSubjectName() { return subjectName; }
        public void setSubjectName(String subjectName) { this.subjectName = subjectName; }
        public BigDecimal getTotalMarks() { return totalMarks; }
        public void setTotalMarks(BigDecimal totalMarks) { this.totalMarks = totalMarks; }
        public String getGrade() { return grade; }
        public void setGrade(String grade) { this.grade = grade; }
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long studentId;
        private String studentName;
        private String rollNumber;
        private BigDecimal previousPercentage;
        private BigDecimal previousGpa;
        private BigDecimal internalMarks;
        private BigDecimal assignmentMarks;
        private BigDecimal practicalMarks;
        private BigDecimal midtermMarks;
        private BigDecimal attendancePercentage;
        private BigDecimal studyHoursWeekly;
        private Integer failedSubjects;
        private Integer completedCredits;
        private List<SubjectBreakdownDTO> subjectBreakdowns;

        public Builder studentId(Long studentId) { this.studentId = studentId; return this; }
        public Builder studentName(String studentName) { this.studentName = studentName; return this; }
        public Builder rollNumber(String rollNumber) { this.rollNumber = rollNumber; return this; }
        public Builder previousPercentage(BigDecimal previousPercentage) { this.previousPercentage = previousPercentage; return this; }
        public Builder previousGpa(BigDecimal previousGpa) { this.previousGpa = previousGpa; return this; }
        public Builder internalMarks(BigDecimal internalMarks) { this.internalMarks = internalMarks; return this; }
        public Builder assignmentMarks(BigDecimal assignmentMarks) { this.assignmentMarks = assignmentMarks; return this; }
        public Builder practicalMarks(BigDecimal practicalMarks) { this.practicalMarks = practicalMarks; return this; }
        public Builder midtermMarks(BigDecimal midtermMarks) { this.midtermMarks = midtermMarks; return this; }
        public Builder attendancePercentage(BigDecimal attendancePercentage) { this.attendancePercentage = attendancePercentage; return this; }
        public Builder studyHoursWeekly(BigDecimal studyHoursWeekly) { this.studyHoursWeekly = studyHoursWeekly; return this; }
        public Builder failedSubjects(Integer failedSubjects) { this.failedSubjects = failedSubjects; return this; }
        public Builder completedCredits(Integer completedCredits) { this.completedCredits = completedCredits; return this; }
        public Builder subjectBreakdowns(List<SubjectBreakdownDTO> subjectBreakdowns) { this.subjectBreakdowns = subjectBreakdowns; return this; }

        public MLPredictionRequestDTO build() {
            return new MLPredictionRequestDTO(studentId, studentName, rollNumber, previousPercentage, previousGpa, internalMarks, assignmentMarks, practicalMarks, midtermMarks, attendancePercentage, studyHoursWeekly, failedSubjects, completedCredits, subjectBreakdowns);
        }
    }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
    public BigDecimal getPreviousPercentage() { return previousPercentage; }
    public void setPreviousPercentage(BigDecimal previousPercentage) { this.previousPercentage = previousPercentage; }
    public BigDecimal getPreviousGpa() { return previousGpa; }
    public void setPreviousGpa(BigDecimal previousGpa) { this.previousGpa = previousGpa; }
    public BigDecimal getInternalMarks() { return internalMarks; }
    public void setInternalMarks(BigDecimal internalMarks) { this.internalMarks = internalMarks; }
    public BigDecimal getAssignmentMarks() { return assignmentMarks; }
    public void setAssignmentMarks(BigDecimal assignmentMarks) { this.assignmentMarks = assignmentMarks; }
    public BigDecimal getPracticalMarks() { return practicalMarks; }
    public void setPracticalMarks(BigDecimal practicalMarks) { this.practicalMarks = practicalMarks; }
    public BigDecimal getMidtermMarks() { return midtermMarks; }
    public void setMidtermMarks(BigDecimal midtermMarks) { this.midtermMarks = midtermMarks; }
    public BigDecimal getAttendancePercentage() { return attendancePercentage; }
    public void setAttendancePercentage(BigDecimal attendancePercentage) { this.attendancePercentage = attendancePercentage; }
    public BigDecimal getStudyHoursWeekly() { return studyHoursWeekly; }
    public void setStudyHoursWeekly(BigDecimal studyHoursWeekly) { this.studyHoursWeekly = studyHoursWeekly; }
    public Integer getFailedSubjects() { return failedSubjects; }
    public void setFailedSubjects(Integer failedSubjects) { this.failedSubjects = failedSubjects; }
    public Integer getCompletedCredits() { return completedCredits; }
    public void setCompletedCredits(Integer completedCredits) { this.completedCredits = completedCredits; }
    public List<SubjectBreakdownDTO> getSubjectBreakdowns() { return subjectBreakdowns; }
    public void setSubjectBreakdowns(List<SubjectBreakdownDTO> subjectBreakdowns) { this.subjectBreakdowns = subjectBreakdowns; }
}
