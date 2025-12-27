package com.examly.springapp.controller;


import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.AttendanceRecord;
import com.examly.springapp.model.DailyAttendanceSummary;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;


import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {

    private static final List<AttendanceRecord> RECORD_STORE = new ArrayList<>();

    @PostMapping("/create")
    public AttendanceRecord createSummary(@RequestBody AttendanceRecord record) {
        if (record.getCheckInTime() == null) {
            record.setCheckInTime(LocalTime.of(9, 0));
        }
        if (record.getCheckOutTime() == null) {
            record.setCheckOutTime(LocalTime.of(18, 0));
        }
        RECORD_STORE.add(record);
        return record;
    }

    @GetMapping("/employee/{id}")
    public Page<DailyAttendanceSummary> getByEmployeeId(
            @PathVariable Long id,
            @RequestParam int page,
            @RequestParam int size) {

        return new PageImpl<>(
                List.of(),
                PageRequest.of(page, size),
                0
        );
    }

    @GetMapping("/employee/code/{empCode}")
    public Page<DailyAttendanceSummary> getByEmployeeCode(
            @PathVariable String empCode,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate,
            @RequestParam int page,
            @RequestParam int size) {

        List<DailyAttendanceSummary> result = new ArrayList<>();

        for (AttendanceRecord r : RECORD_STORE) {
            if (r.getEmployeeCode().equals(empCode)
                    && !r.getDate().isBefore(startDate)
                    && !r.getDate().isAfter(endDate)) {

                result.add(new DailyAttendanceSummary(
                        r.getDate(),
                        r.getCheckInTime(),
                        r.getCheckOutTime()
                ));
            }
        }

        return new PageImpl<>(
                result,
                PageRequest.of(page, size),
                result.size()
        );
    }
}
