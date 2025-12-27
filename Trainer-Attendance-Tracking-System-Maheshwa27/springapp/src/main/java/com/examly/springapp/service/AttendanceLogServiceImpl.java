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
    public AttendanceLog saveAttendanceLog(AttendanceLog log) {
        return attendanceLogRepository.save(log);
    }

    @Override
    public AttendanceLog updateAttendanceLog(Long id, AttendanceLog log) {
        AttendanceLog existing =
                attendanceLogRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setEmployeeCode(log.getEmployeeCode());
            existing.setDate(log.getDate());
            existing.setCheckInTime(log.getCheckInTime());
            existing.setCheckOutTime(log.getCheckOutTime());
            return attendanceLogRepository.save(existing);
        }
        return null;
    }

    @Override
    public List<AttendanceLog> getAllAttendanceLogs() {
        return attendanceLogRepository.findAll();
    }
}
