package com.attendance_service.controller;

import org.springframework.web.bind.annotation.*;

import com.attendance_service.model.Attendance;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    @GetMapping("/{id}")
    public Attendance getAttendance(@PathVariable int id) {

        return new Attendance(
                id,
                25
        );
    }
}