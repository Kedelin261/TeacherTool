package com.kenneth.teacherautomation.controller;

import com.kenneth.teacherautomation.dto.AttendanceRequest;
import com.kenneth.teacherautomation.model.AttendanceRecord;
import com.kenneth.teacherautomation.service.AttendanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping
    public AttendanceRecord save(@RequestBody AttendanceRequest request) {
        return attendanceService.save(request);
    }

    @GetMapping
    public List<AttendanceRecord> getAll() {
        return attendanceService.getAll();
    }
}