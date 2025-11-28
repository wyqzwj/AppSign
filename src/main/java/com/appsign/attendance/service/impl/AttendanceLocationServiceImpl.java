package com.appsign.attendance.service.impl;

import com.appsign.attendance.entity.AttendanceLocation;
import com.appsign.attendance.mapper.AttendanceLocationMapper;
import com.appsign.attendance.service.AttendanceLocationService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceLocationServiceImpl extends ServiceImpl<AttendanceLocationMapper, AttendanceLocation> implements AttendanceLocationService {

    @Override
    public boolean isWithinRange(Double latitude, Double longitude) {
        // 获取所有激活的打卡地点
        List<AttendanceLocation> locations = list(new QueryWrapper<AttendanceLocation>().eq("status", "active"));
        
        for (AttendanceLocation location : locations) {
            double distance = calculateDistance(latitude, longitude, location.getLatitude(), location.getLongitude());
            if (distance <= location.getRadius()) {
                return true;
            }
        }
        return false;
    }

    /**
     * 计算两个经纬度之间的距离（米）
     */
    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final double R = 6371000; // 地球半径（米）
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }
}