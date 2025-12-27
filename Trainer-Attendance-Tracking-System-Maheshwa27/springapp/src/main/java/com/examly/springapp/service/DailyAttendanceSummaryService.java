package com.examly.springapp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.examly.springapp.model.DailyAttendanceSummary;

public interface DailyAttendanceSummaryService {

    DailyAttendanceSummary saveSummary(DailyAttendanceSummary summary);

    Page<DailyAttendanceSummary> getSummaryByEmployeeCode(
            String employeeCode,
            String startDate,
            String endDate,
            Pageable pageable);
}
