package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;

@Service
public class AttendanceLogServiceImpl implements AttendanceLogService {

    @Autowired
    private AttendanceLogRepository attendanceLogRepository;

    @Override
    public AttendanceLog addAttendanceLog(AttendanceLog attendanceLog) {
        return attendanceLogRepository.save(attendanceLog);
    }

    @Override
    public AttendanceLog updateAttendanceLog(Long id, AttendanceLog attendanceLog) {
        AttendanceLog existing = attendanceLogRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setEmployeeCode(attendanceLog.getEmployeeCode());
            existing.setDate(attendanceLog.getDate());
            existing.setCheckInTime(attendanceLog.getCheckInTime());
            existing.setCheckOutTime(attendanceLog.getCheckOutTime());
            return attendanceLogRepository.save(existing);
        }
        return null;
    }

    @Override
    public List<AttendanceLog> getAllAttendanceLogs() {
        return attendanceLogRepository.findAll();
    }
}
