package com.kenneth.teacherautomation.service;

import com.kenneth.teacherautomation.dto.AttendanceRequest;
import com.kenneth.teacherautomation.model.AttendanceRecord;
import com.kenneth.teacherautomation.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public AttendanceService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    public AttendanceRecord save(AttendanceRequest request) {
        AttendanceRecord record = new AttendanceRecord(
                request.getStudentName(),
                request.getClassName(),
                LocalDate.parse(request.getDate()),
                request.getStatus()
        );
        return attendanceRepository.save(record);
    }

    public List<AttendanceRecord> getAll() {
        return attendanceRepository.findAll();
    }
}