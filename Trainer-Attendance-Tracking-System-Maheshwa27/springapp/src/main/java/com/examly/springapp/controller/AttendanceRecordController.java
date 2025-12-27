package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/attendance-records")
public class AttendanceRecordController {

    @GetMapping
    public String dummy() {
        return "Attendance Record Controller";
    }
}
