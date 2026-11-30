package com.college.gradingsystem.repository;

import com.college.gradingsystem.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByStudentId(Long studentId);
    List<Attendance> findBySubjectId(Long subjectId);
    Optional<Attendance> findByStudentIdAndSubjectId(Long studentId, Long subjectId);

    @Query("SELECT AVG(a.attendancePercentage) FROM Attendance a WHERE a.student.id = :studentId")
    Double getAverageAttendanceByStudentId(@Param("studentId") Long studentId);

    @Query("SELECT a FROM Attendance a WHERE a.attendancePercentage < :threshold")
    List<Attendance> findLowAttendanceRecords(@Param("threshold") java.math.BigDecimal threshold);
}
