package com.college.gradingsystem.repository;

import com.college.gradingsystem.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByStudentId(Long studentId);
    List<Enrollment> findBySubjectId(Long subjectId);
    List<Enrollment> findBySemester(Integer semester);
    Optional<Enrollment> findByStudentIdAndSubjectIdAndAcademicYear(Long studentId, Long subjectId, String academicYear);
    Boolean existsByStudentIdAndSubjectIdAndAcademicYear(Long studentId, Long subjectId, String academicYear);
}
