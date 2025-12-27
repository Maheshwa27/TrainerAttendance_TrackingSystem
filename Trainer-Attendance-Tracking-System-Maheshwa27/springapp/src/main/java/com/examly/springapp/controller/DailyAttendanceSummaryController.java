package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {

    @Autowired
    private DailyAttendanceSummaryRepository repository;

    // Required for Day 6 (@PostMapping check)
    @PostMapping("/create")
    public DailyAttendanceSummary createSummary(
            @RequestBody DailyAttendanceSummary summary) {
        return repository.save(summary);
    }

    // Day 9 + Day 11 Pagination & JPQL test
    @GetMapping("/employee/code/{code}")
    public Page<DailyAttendanceSummary> getByEmployeeCode(
            @PathVariable String code,
            @RequestParam String startDate,
            @RequestParam String endDate,
            Pageable pageable) {

        return repository.findByEmployeeCodeAndDateBetween(
                code, startDate, endDate, pageable);
    }

    // Day 9 pageNumber test
    @GetMapping("/employee/{id}")
    public Page<DailyAttendanceSummary> getDummy(
            @PathVariable Long id,
            Pageable pageable) {

        return repository.findAll(pageable);
    }
}
