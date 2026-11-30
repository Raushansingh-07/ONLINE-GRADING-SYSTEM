package com.college.gradingsystem.repository;

import com.college.gradingsystem.entity.Recommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecommendationRepository extends JpaRepository<Recommendation, Long> {
    List<Recommendation> findByStudentIdOrderByCreatedAtDesc(Long studentId);
    List<Recommendation> findByStudentIdAndIsReadFalse(Long studentId);
    List<Recommendation> findByPriority(Recommendation.Priority priority);
}
