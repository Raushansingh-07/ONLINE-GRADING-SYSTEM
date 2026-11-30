package com.college.gradingsystem.service;

import com.college.gradingsystem.config.GradeScaleConfig;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class GradeCalculationService {

    private final GradeScaleConfig gradeScaleConfig;

    public GradeCalculationService(GradeScaleConfig gradeScaleConfig) {
        this.gradeScaleConfig = gradeScaleConfig;
    }

    public static class GradeResult {
        private final String grade;
        private final BigDecimal gradePoint;
        private final boolean isPassed;

        public GradeResult(String grade, BigDecimal gradePoint, boolean isPassed) {
            this.grade = grade;
            this.gradePoint = gradePoint;
            this.isPassed = isPassed;
        }

        public String getGrade() { return grade; }
        public BigDecimal getGradePoint() { return gradePoint; }
        public boolean isPassed() { return isPassed; }
    }

    public BigDecimal calculateTotalMarks(BigDecimal internal, BigDecimal assignment,
                                         BigDecimal practical, BigDecimal midterm, BigDecimal finalExam) {
        BigDecimal total = BigDecimal.ZERO;
        if (internal != null) total = total.add(internal);
        if (assignment != null) total = total.add(assignment);
        if (practical != null) total = total.add(practical);
        if (midterm != null) total = total.add(midterm);
        if (finalExam != null) total = total.add(finalExam);
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculatePercentage(BigDecimal totalMarks, BigDecimal maxMarks) {
        if (maxMarks == null || maxMarks.compareTo(BigDecimal.ZERO) <= 0) {
            maxMarks = BigDecimal.valueOf(100.0);
        }
        return totalMarks.multiply(BigDecimal.valueOf(100.0))
                .divide(maxMarks, 2, RoundingMode.HALF_UP);
    }

    public GradeResult determineGrade(BigDecimal percentage) {
        if (percentage == null) {
            percentage = BigDecimal.ZERO;
        }

        if (percentage.compareTo(gradeScaleConfig.getAPlus().getMin()) >= 0) {
            return new GradeResult("A+", gradeScaleConfig.getAPlus().getPoints(), true);
        } else if (percentage.compareTo(gradeScaleConfig.getA().getMin()) >= 0) {
            return new GradeResult("A", gradeScaleConfig.getA().getPoints(), true);
        } else if (percentage.compareTo(gradeScaleConfig.getBPlus().getMin()) >= 0) {
            return new GradeResult("B+", gradeScaleConfig.getBPlus().getPoints(), true);
        } else if (percentage.compareTo(gradeScaleConfig.getB().getMin()) >= 0) {
            return new GradeResult("B", gradeScaleConfig.getB().getPoints(), true);
        } else if (percentage.compareTo(gradeScaleConfig.getC().getMin()) >= 0) {
            return new GradeResult("C", gradeScaleConfig.getC().getPoints(), true);
        } else if (percentage.compareTo(gradeScaleConfig.getD().getMin()) >= 0) {
            return new GradeResult("D", gradeScaleConfig.getD().getPoints(), true);
        } else {
            return new GradeResult("F", gradeScaleConfig.getF().getPoints(), false);
        }
    }

    public BigDecimal calculateGPA(List<BigDecimal> gradePoints, List<Integer> credits) {
        if (gradePoints == null || credits == null || gradePoints.isEmpty() || gradePoints.size() != credits.size()) {
            return BigDecimal.ZERO;
        }

        BigDecimal totalWeightedPoints = BigDecimal.ZERO;
        int totalCredits = 0;

        for (int i = 0; i < gradePoints.size(); i++) {
            BigDecimal gp = gradePoints.get(i) != null ? gradePoints.get(i) : BigDecimal.ZERO;
            int credit = credits.get(i) != null ? credits.get(i) : 3;
            totalWeightedPoints = totalWeightedPoints.add(gp.multiply(BigDecimal.valueOf(credit)));
            totalCredits += credit;
        }

        if (totalCredits == 0) return BigDecimal.ZERO;

        return totalWeightedPoints.divide(BigDecimal.valueOf(totalCredits), 2, RoundingMode.HALF_UP);
    }
}
