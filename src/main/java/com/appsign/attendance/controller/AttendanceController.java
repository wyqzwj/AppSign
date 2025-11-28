package com.appsign.attendance.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.appsign.attendance.common.Result;
import com.appsign.attendance.entity.AttendanceRecord;
import com.appsign.attendance.entity.AttendanceStatistics;
import com.appsign.attendance.service.AttendanceRecordService;
import com.appsign.attendance.service.AttendanceStatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Calendar;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/attendance")
@SaCheckLogin
public class AttendanceController {

    @Autowired
    private AttendanceRecordService attendanceRecordService;

    @Autowired
    private AttendanceStatisticsService statisticsService;

    // 照片存储路径
    private static final String PHOTO_PATH = "D:/projects/AppSign/attendance-backend/src/main/resources/static/photos/";

    @PostMapping("/clockIn")
    public Result clockIn(@RequestParam Double latitude, @RequestParam Double longitude, @RequestParam MultipartFile photo) {
        Long userId = cn.dev33.satoken.stp.StpUtil.getLoginIdAsLong();

        // 保存照片
        String photoPath = savePhoto(photo);
        if (photoPath == null) {
            return Result.error("照片上传失败");
        }

        // 执行签到
        boolean success = attendanceRecordService.clockIn(userId, latitude, longitude, photoPath);
        return success ? Result.success("签到成功") : Result.error("签到失败，可能位置不在范围内或已签到");
    }

    @PostMapping("/clockOut")
    public Result clockOut(@RequestParam Double latitude, @RequestParam Double longitude, @RequestParam MultipartFile photo) {
        Long userId = cn.dev33.satoken.stp.StpUtil.getLoginIdAsLong();

        // 保存照片
        String photoPath = savePhoto(photo);
        if (photoPath == null) {
            return Result.error("照片上传失败");
        }

        // 执行签退
        boolean success = attendanceRecordService.clockOut(userId, latitude, longitude, photoPath);
        return success ? Result.success("签退成功") : Result.error("签退失败，可能位置不在范围内、未签到或已签退");
    }

    @GetMapping("/today")
    public Result getTodayRecord() {
        Long userId = cn.dev33.satoken.stp.StpUtil.getLoginIdAsLong();
        AttendanceRecord record = attendanceRecordService.getTodayRecord(userId);
        return Result.success("获取成功", record);
    }

    @GetMapping("/month/{year}/{month}")
    public Result getRecordsByMonth(@PathVariable int year, @PathVariable int month) {
        Long userId = cn.dev33.satoken.stp.StpUtil.getLoginIdAsLong();
        List<AttendanceRecord> records = attendanceRecordService.getRecordsByMonth(userId, year, month);
        return Result.success("获取成功", records);
    }

    @GetMapping("/statistics/{year}/{month}")
    public Result getStatisticsByMonth(@PathVariable int year, @PathVariable int month) {
        Long userId = cn.dev33.satoken.stp.StpUtil.getLoginIdAsLong();
        AttendanceStatistics statistics = statisticsService.getStatisticsByMonth(userId, year, month);
        return Result.success("获取成功", statistics);
    }

    /**
     * 保存打卡照片
     */
    private String savePhoto(MultipartFile photo) {
        if (photo.isEmpty()) {
            return null;
        }

        // 创建存储目录
        File directory = new File(PHOTO_PATH);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        // 生成唯一文件名
        String filename = UUID.randomUUID().toString() + ".jpg";
        File dest = new File(directory, filename);

        try {
            photo.transferTo(dest);
            return "/photos/" + filename;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
