package com.kenneth.teacherautomation.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class AttendanceRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentName;
    private String className;
    private LocalDate date;
    private String status;

    public AttendanceRecord() {
    }

    public AttendanceRecord(String studentName, String className, LocalDate date, String status) {
        this.studentName = studentName;
        this.className = className;
        this.date = date;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}