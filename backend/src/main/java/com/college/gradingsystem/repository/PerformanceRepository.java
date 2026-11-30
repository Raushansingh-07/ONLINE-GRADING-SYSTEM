package com.college.gradingsystem.repository;

import com.college.gradingsystem.entity.Performance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PerformanceRepository extends JpaRepository<Performance, Long> {
    List<Performance> findByStudentId(Long studentId);
    Optional<Performance> findByStudentIdAndSemester(Long studentId, Integer semester);
    List<Performance> findBySemesterOrderByGpaDesc(Integer semester);
    List<Performance> findByPerformanceStatus(Performance.PerformanceStatus status);

    @Query("SELECT AVG(p.gpa) FROM Performance p WHERE p.semester = :semester")
    Double getAverageGpaBySemester(@Param("semester") Integer semester);

    @Query("SELECT AVG(p.gpa) FROM Performance p")
    Double getOverallAverageGpa();

    @Query("SELECT AVG(p.percentage) FROM Performance p")
    Double getOverallAveragePercentage();

    @Query("SELECT p FROM Performance p ORDER BY p.gpa DESC")
    List<Performance> findTopPerformers();
}
