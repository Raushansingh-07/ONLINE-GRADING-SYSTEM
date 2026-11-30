package com.college.gradingsystem.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class AnalyticsSummaryDTO {
    private long totalStudents;
    private long totalTeachers;
    private long totalSubjects;
    private BigDecimal averageGpa;
    private BigDecimal averagePercentage;
    private double passPercentage;
    private double failPercentage;
    private long highRiskCount;
    private long mediumRiskCount;
    private long lowRiskCount;
    private Map<String, Long> gradeDistribution;
    private Map<String, Double> subjectWisePassRates;
    private List<StudentDTO> topPerformingStudents;
    private List<StudentDTO> highRiskStudents;

    public AnalyticsSummaryDTO() {}

    public AnalyticsSummaryDTO(long totalStudents, long totalTeachers, long totalSubjects, BigDecimal averageGpa,
                               BigDecimal averagePercentage, double passPercentage, double failPercentage,
                               long highRiskCount, long mediumRiskCount, long lowRiskCount,
                               Map<String, Long> gradeDistribution, Map<String, Double> subjectWisePassRates,
                               List<StudentDTO> topPerformingStudents, List<StudentDTO> highRiskStudents) {
        this.totalStudents = totalStudents;
        this.totalTeachers = totalTeachers;
        this.totalSubjects = totalSubjects;
        this.averageGpa = averageGpa;
        this.averagePercentage = averagePercentage;
        this.passPercentage = passPercentage;
        this.failPercentage = failPercentage;
        this.highRiskCount = highRiskCount;
        this.mediumRiskCount = mediumRiskCount;
        this.lowRiskCount = lowRiskCount;
        this.gradeDistribution = gradeDistribution;
        this.subjectWisePassRates = subjectWisePassRates;
        this.topPerformingStudents = topPerformingStudents;
        this.highRiskStudents = highRiskStudents;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private long totalStudents;
        private long totalTeachers;
        private long totalSubjects;
        private BigDecimal averageGpa;
        private BigDecimal averagePercentage;
        private double passPercentage;
        private double failPercentage;
        private long highRiskCount;
        private long mediumRiskCount;
        private long lowRiskCount;
        private Map<String, Long> gradeDistribution;
        private Map<String, Double> subjectWisePassRates;
        private List<StudentDTO> topPerformingStudents;
        private List<StudentDTO> highRiskStudents;

        public Builder totalStudents(long totalStudents) { this.totalStudents = totalStudents; return this; }
        public Builder totalTeachers(long totalTeachers) { this.totalTeachers = totalTeachers; return this; }
        public Builder totalSubjects(long totalSubjects) { this.totalSubjects = totalSubjects; return this; }
        public Builder averageGpa(BigDecimal averageGpa) { this.averageGpa = averageGpa; return this; }
        public Builder averagePercentage(BigDecimal averagePercentage) { this.averagePercentage = averagePercentage; return this; }
        public Builder passPercentage(double passPercentage) { this.passPercentage = passPercentage; return this; }
        public Builder failPercentage(double failPercentage) { this.failPercentage = failPercentage; return this; }
        public Builder highRiskCount(long highRiskCount) { this.highRiskCount = highRiskCount; return this; }
        public Builder mediumRiskCount(long mediumRiskCount) { this.mediumRiskCount = mediumRiskCount; return this; }
        public Builder lowRiskCount(long lowRiskCount) { this.lowRiskCount = lowRiskCount; return this; }
        public Builder gradeDistribution(Map<String, Long> gradeDistribution) { this.gradeDistribution = gradeDistribution; return this; }
        public Builder subjectWisePassRates(Map<String, Double> subjectWisePassRates) { this.subjectWisePassRates = subjectWisePassRates; return this; }
        public Builder topPerformingStudents(List<StudentDTO> topPerformingStudents) { this.topPerformingStudents = topPerformingStudents; return this; }
        public Builder highRiskStudents(List<StudentDTO> highRiskStudents) { this.highRiskStudents = highRiskStudents; return this; }

        public AnalyticsSummaryDTO build() {
            return new AnalyticsSummaryDTO(totalStudents, totalTeachers, totalSubjects, averageGpa, averagePercentage, passPercentage, failPercentage, highRiskCount, mediumRiskCount, lowRiskCount, gradeDistribution, subjectWisePassRates, topPerformingStudents, highRiskStudents);
        }
    }

    public long getTotalStudents() { return totalStudents; }
    public void setTotalStudents(long totalStudents) { this.totalStudents = totalStudents; }
    public long getTotalTeachers() { return totalTeachers; }
    public void setTotalTeachers(long totalTeachers) { this.totalTeachers = totalTeachers; }
    public long getTotalSubjects() { return totalSubjects; }
    public void setTotalSubjects(long totalSubjects) { this.totalSubjects = totalSubjects; }
    public BigDecimal getAverageGpa() { return averageGpa; }
    public void setAverageGpa(BigDecimal averageGpa) { this.averageGpa = averageGpa; }
    public BigDecimal getAveragePercentage() { return averagePercentage; }
    public void setAveragePercentage(BigDecimal averagePercentage) { this.averagePercentage = averagePercentage; }
    public double getPassPercentage() { return passPercentage; }
    public void setPassPercentage(double passPercentage) { this.passPercentage = passPercentage; }
    public double getFailPercentage() { return failPercentage; }
    public void setFailPercentage(double failPercentage) { this.failPercentage = failPercentage; }
    public long getHighRiskCount() { return highRiskCount; }
    public void setHighRiskCount(long highRiskCount) { this.highRiskCount = highRiskCount; }
    public long getMediumRiskCount() { return mediumRiskCount; }
    public void setMediumRiskCount(long mediumRiskCount) { this.mediumRiskCount = mediumRiskCount; }
    public long getLowRiskCount() { return lowRiskCount; }
    public void setLowRiskCount(long lowRiskCount) { this.lowRiskCount = lowRiskCount; }
    public Map<String, Long> getGradeDistribution() { return gradeDistribution; }
    public void setGradeDistribution(Map<String, Long> gradeDistribution) { this.gradeDistribution = gradeDistribution; }
    public Map<String, Double> getSubjectWisePassRates() { return subjectWisePassRates; }
    public void setSubjectWisePassRates(Map<String, Double> subjectWisePassRates) { this.subjectWisePassRates = subjectWisePassRates; }
    public List<StudentDTO> getTopPerformingStudents() { return topPerformingStudents; }
    public void setTopPerformingStudents(List<StudentDTO> topPerformingStudents) { this.topPerformingStudents = topPerformingStudents; }
    public List<StudentDTO> getHighRiskStudents() { return highRiskStudents; }
    public void setHighRiskStudents(List<StudentDTO> highRiskStudents) { this.highRiskStudents = highRiskStudents; }
}
