package com.college.gradingsystem.repository;

import com.college.gradingsystem.entity.Mark;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MarkRepository extends JpaRepository<Mark, Long> {
    List<Mark> findByStudentId(Long studentId);
    List<Mark> findBySubjectId(Long subjectId);
    Optional<Mark> findByStudentIdAndSubjectId(Long studentId, Long subjectId);
    
    @Query("SELECT m FROM Mark m WHERE m.student.semester = :semester")
    List<Mark> findBySemester(@Param("semester") Integer semester);

    @Query("SELECT m FROM Mark m WHERE m.isPassed = false")
    List<Mark> findFailingMarks();

    @Query("SELECT AVG(m.totalMarks) FROM Mark m WHERE m.subject.id = :subjectId")
    Double getSubjectAverageMarks(@Param("subjectId") Long subjectId);

    @Query("SELECT COUNT(m) FROM Mark m WHERE m.isPassed = true")
    long countPassedMarks();

    @Query("SELECT COUNT(m) FROM Mark m WHERE m.isPassed = false")
    long countFailedMarks();
}
