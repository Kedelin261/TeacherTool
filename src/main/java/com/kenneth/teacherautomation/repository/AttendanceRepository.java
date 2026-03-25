package com.kenneth.teacherautomation.repository;

import com.kenneth.teacherautomation.model.AttendanceRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceRepository extends JpaRepository<AttendanceRecord, Long> {
}