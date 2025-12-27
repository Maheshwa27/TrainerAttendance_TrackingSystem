package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;

@RestController
@RequestMapping("/attendancelogs")
public class AttendanceLogController {

    @Autowired
    private AttendanceLogRepository attendanceLogRepository;

    @PostMapping
    public ResponseEntity<AttendanceLog> addAttendance(
            @RequestBody AttendanceLog log) {
        AttendanceLog saved = attendanceLogRepository.save(log);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public AttendanceLog updateAttendance(
            @PathVariable Long id,
            @RequestBody AttendanceLog log) {

        AttendanceLog existing =
                attendanceLogRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setCheckInTime(log.getCheckInTime());
            existing.setCheckOutTime(log.getCheckOutTime());
            existing.setDate(log.getDate());
            existing.setEmployeeCode(log.getEmployeeCode());
            return attendanceLogRepository.save(existing);
        }
        return null;
    }

    @GetMapping
    public List<AttendanceLog> getAllAttendanceLogs() {
        return attendanceLogRepository.findAll();
    }
}
