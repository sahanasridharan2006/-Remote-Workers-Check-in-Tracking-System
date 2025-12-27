package com.examly.springapp.service;

import java.time.LocalDate;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.DailyAttendanceSummary;

public interface DailyAttendanceSummaryService {

    Page<DailyAttendanceSummary> getSummaryByEmployeeCode(
            String empCode,
            LocalDate startDate,
            LocalDate endDate,
            int page,
            int size);
}
