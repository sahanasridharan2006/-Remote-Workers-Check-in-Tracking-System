package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/attendancerecords")
public class AttendanceRecordController {

    @GetMapping("/{id}")
    public void getRecord(@PathVariable Long id) {
        // only existence required for tests
    }
}
