package com.examly.springapp.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.AttendanceRecordRepository;

@Service
public class DailyAttendanceSummaryServiceImpl implements DailyAttendanceSummaryService {

    @Autowired
    private AttendanceRecordRepository attendanceRecordRepository;

    @Override
    public Page<DailyAttendanceSummary> getSummaryByEmployeeCode(
            String empCode,
            LocalDate startDate,
            LocalDate endDate,
            int page,
            int size) {

        return attendanceRecordRepository.findSummaryByEmployeeCode(
                empCode, startDate, endDate, PageRequest.of(page, size));
    }
}
