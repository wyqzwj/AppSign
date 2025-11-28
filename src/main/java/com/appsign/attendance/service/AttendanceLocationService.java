package com.appsign.attendance.service;

import com.appsign.attendance.entity.AttendanceLocation;
import com.baomidou.mybatisplus.extension.service.IService;

public interface AttendanceLocationService extends IService<AttendanceLocation> {
    boolean isWithinRange(Double latitude, Double longitude);
}