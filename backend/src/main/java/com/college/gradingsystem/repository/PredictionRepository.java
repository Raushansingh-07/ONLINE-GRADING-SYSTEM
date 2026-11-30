package com.college.gradingsystem.repository;

import com.college.gradingsystem.entity.Prediction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PredictionRepository extends JpaRepository<Prediction, Long> {
    List<Prediction> findByStudentId(Long studentId);
    Optional<Prediction> findTopByStudentIdOrderByPredictionDateDesc(Long studentId);
    List<Prediction> findByRiskLevel(Prediction.RiskLevel riskLevel);

    @Query("SELECT COUNT(p) FROM Prediction p WHERE p.riskLevel = :riskLevel")
    long countByRiskLevel(@Param("riskLevel") Prediction.RiskLevel riskLevel);

    @Query("SELECT p FROM Prediction p WHERE p.predictionDate IN " +
           "(SELECT MAX(p2.predictionDate) FROM Prediction p2 GROUP BY p2.student.id)")
    List<Prediction> findLatestPredictionsForAllStudents();
}
