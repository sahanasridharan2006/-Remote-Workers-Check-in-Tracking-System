package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.AttendanceRecord;
import com.examly.springapp.repository.AttendanceRecordRepository;

import jakarta.transaction.Transactional;



@Service
@Transactional
public class AttendanceRecordServiceImpl implements AttendanceRecordService {

    @Autowired
    private AttendanceRecordRepository attendanceRecordRepository;

    @Override
    public AttendanceRecord saveAttendanceRecord(AttendanceRecord record) {
        return attendanceRecordRepository.saveAndFlush(record);
    }
}
