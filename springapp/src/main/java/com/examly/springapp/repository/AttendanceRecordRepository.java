package com.examly.springapp.repository;
import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.AttendanceRecord;
import com.examly.springapp.model.DailyAttendanceSummary;

@Repository

public interface AttendanceRecordRepository extends JpaRepository<AttendanceRecord, Long> {

    @Query("SELECT new com.examly.springapp.model.DailyAttendanceSummary(a.date, a.checkInTime, a.checkOutTime) " +
           "FROM AttendanceRecord a WHERE a.employeeCode = :empCode " +
           "AND a.date BETWEEN :startDate AND :endDate")
    Page<DailyAttendanceSummary> findSummaryByEmployeeCode(
            @Param("empCode") String empCode,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            Pageable pageable);
}
