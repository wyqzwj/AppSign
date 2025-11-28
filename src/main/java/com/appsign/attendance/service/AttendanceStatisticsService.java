package com.appsign.attendance.service;

import com.appsign.attendance.entity.AttendanceStatistics;
import com.baomidou.mybatisplus.extension.service.IService;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface AttendanceStatisticsService extends IService<AttendanceStatistics> {
    AttendanceStatistics getStatisticsByMonth(Long userId, int year, int month);
    void generateStatistics(int year, int month);
    void exportStatistics(HttpServletResponse response, int year, int month) throws IOException;
}