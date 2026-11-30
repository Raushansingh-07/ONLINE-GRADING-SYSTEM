package com.college.gradingsystem.repository;

import com.college.gradingsystem.entity.AcademicYear;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AcademicYearRepository extends JpaRepository<AcademicYear, Long> {
    Optional<AcademicYear> findByYearCode(String yearCode);
    List<AcademicYear> findByStatus(AcademicYear.AcademicStatus status);
}
