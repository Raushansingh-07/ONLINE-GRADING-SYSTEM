package com.college.gradingsystem.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
@ConfigurationProperties(prefix = "grading.scale")
public class GradeScaleConfig {

    private GradeThreshold aPlus = new GradeThreshold(BigDecimal.valueOf(90.0), BigDecimal.valueOf(10.0), "A+");
    private GradeThreshold a = new GradeThreshold(BigDecimal.valueOf(80.0), BigDecimal.valueOf(9.0), "A");
    private GradeThreshold bPlus = new GradeThreshold(BigDecimal.valueOf(70.0), BigDecimal.valueOf(8.0), "B+");
    private GradeThreshold b = new GradeThreshold(BigDecimal.valueOf(60.0), BigDecimal.valueOf(7.0), "B");
    private GradeThreshold c = new GradeThreshold(BigDecimal.valueOf(50.0), BigDecimal.valueOf(6.0), "C");
    private GradeThreshold d = new GradeThreshold(BigDecimal.valueOf(40.0), BigDecimal.valueOf(5.0), "D");
    private GradeThreshold f = new GradeThreshold(BigDecimal.valueOf(0.0), BigDecimal.valueOf(0.0), "F");

    public GradeScaleConfig() {}

    public GradeThreshold getAPlus() { return aPlus; }
    public void setAPlus(GradeThreshold aPlus) { this.aPlus = aPlus; }

    public GradeThreshold getA() { return a; }
    public void setA(GradeThreshold a) { this.a = a; }

    public GradeThreshold getBPlus() { return bPlus; }
    public void setBPlus(GradeThreshold bPlus) { this.bPlus = bPlus; }

    public GradeThreshold getB() { return b; }
    public void setB(GradeThreshold b) { this.b = b; }

    public GradeThreshold getC() { return c; }
    public void setC(GradeThreshold c) { this.c = c; }

    public GradeThreshold getD() { return d; }
    public void setD(GradeThreshold d) { this.d = d; }

    public GradeThreshold getF() { return f; }
    public void setF(GradeThreshold f) { this.f = f; }

    public static class GradeThreshold {
        private BigDecimal min;
        private BigDecimal points;
        private String grade;

        public GradeThreshold() {}

        public GradeThreshold(BigDecimal min, BigDecimal points, String grade) {
            this.min = min;
            this.points = points;
            this.grade = grade;
        }

        public BigDecimal getMin() { return min; }
        public void setMin(BigDecimal min) { this.min = min; }

        public BigDecimal getPoints() { return points; }
        public void setPoints(BigDecimal points) { this.points = points; }

        public String getGrade() { return grade; }
        public void setGrade(String grade) { this.grade = grade; }
    }
}
