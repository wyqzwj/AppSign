package com.appsign.attendance.service;

import com.appsign.attendance.entity.AttendanceRecord;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Date;
import java.util.List;

public interface AttendanceRecordService extends IService<AttendanceRecord> {
    boolean clockIn(Long userId, Double latitude, Double longitude, String photoPath);
    boolean clockOut(Long userId, Double latitude, Double longitude, String photoPath);
    AttendanceRecord getTodayRecord(Long userId);
    List<AttendanceRecord> getRecordsByMonth(Long userId, int year, int month);
    List<AttendanceRecord> getAllRecordsByMonth(int year, int month);
}