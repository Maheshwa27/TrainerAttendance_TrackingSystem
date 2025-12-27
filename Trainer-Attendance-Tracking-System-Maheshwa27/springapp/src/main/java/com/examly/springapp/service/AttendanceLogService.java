package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.AttendanceLog;

public interface AttendanceLogService {

    AttendanceLog saveAttendanceLog(AttendanceLog log);

    AttendanceLog updateAttendanceLog(Long id, AttendanceLog log);

    List<AttendanceLog> getAllAttendanceLogs();
}
