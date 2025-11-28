package com.appsign.attendance.controller;

import com.appsign.attendance.common.Result;
import com.appsign.attendance.entity.*;
import com.appsign.attendance.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import cn.dev33.satoken.annotation.SaCheckRole;
import cn.dev33.satoken.stp.StpUtil;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@SaCheckRole("admin") // 只有管理员角色可以访问
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private AttendanceRuleService attendanceRuleService;

    @Autowired
    private AttendanceLocationService attendanceLocationService;

    @Autowired
    private AttendanceRecordService attendanceRecordService;

    @Autowired
    private AttendanceStatisticsService attendanceStatisticsService;

    // 1. 用户管理
    @GetMapping("/users")
    public Result<List<User>> getAllUsers() {
        List<User> users = userService.list();
        return Result.success(users);
    }

    @PostMapping("/users")
    public Result<User> addUser(@RequestBody User user) {
        userService.save(user);
        return Result.success(user);
    }

    @PutMapping("/users/{id}")
    public Result<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        userService.updateById(user);
        return Result.success(user);
    }

    @DeleteMapping("/users/{id}")
    public Result<Void> deleteUser(@PathVariable Long id) {
        userService.removeById(id);
        return Result.success();
    }

    // 2. 规则管理
    @GetMapping("/rules")
    public Result<List<AttendanceRule>> getAllRules() {
        List<AttendanceRule> rules = attendanceRuleService.list();
        return Result.success(rules);
    }

    @PostMapping("/rules")
    public Result<AttendanceRule> addRule(@RequestBody AttendanceRule rule) {
        attendanceRuleService.save(rule);
        return Result.success(rule);
    }

    @PutMapping("/rules/{id}")
    public Result<AttendanceRule> updateRule(@PathVariable Long id, @RequestBody AttendanceRule rule) {
        rule.setId(id);
        attendanceRuleService.updateById(rule);
        return Result.success(rule);
    }

    @DeleteMapping("/rules/{id}")
    public Result<Void> deleteRule(@PathVariable Long id) {
        attendanceRuleService.removeById(id);
        return Result.success();
    }

    // 3. 位置管理
    @GetMapping("/locations")
    public Result<List<AttendanceLocation>> getAllLocations() {
        List<AttendanceLocation> locations = attendanceLocationService.list();
        return Result.success(locations);
    }

    @PostMapping("/locations")
    public Result<AttendanceLocation> addLocation(@RequestBody AttendanceLocation location) {
        attendanceLocationService.save(location);
        return Result.success(location);
    }

    @PutMapping("/locations/{id}")
    public Result<AttendanceLocation> updateLocation(@PathVariable Long id, @RequestBody AttendanceLocation location) {
        location.setId(id);
        attendanceLocationService.updateById(location);
        return Result.success(location);
    }

    @DeleteMapping("/locations/{id}")
    public Result<Void> deleteLocation(@PathVariable Long id) {
        attendanceLocationService.removeById(id);
        return Result.success();
    }

    // 4. 考勤记录查询
    @GetMapping("/attendance/records")
    public Result<List<AttendanceRecord>> getAllAttendanceRecords() {
        List<AttendanceRecord> records = attendanceRecordService.list();
        return Result.success(records);
    }

    @GetMapping("/attendance/records/user/{userId}/{year}/{month}")
    public Result<List<AttendanceRecord>> getRecordsByUser(@PathVariable Long userId, @PathVariable int year, @PathVariable int month) {
        List<AttendanceRecord> records = attendanceRecordService.getRecordsByMonth(userId, year, month);
        return Result.success(records);
    }

    // 5. 考勤统计
    @GetMapping("/statistics")
    public Result<List<AttendanceStatistics>> getAllStatistics() {
        List<AttendanceStatistics> statistics = attendanceStatisticsService.list();
        return Result.success(statistics);
    }

    @GetMapping("/statistics/user/{userId}/{year}/{month}")
    public Result<AttendanceStatistics> getStatisticsByUser(@PathVariable Long userId, @PathVariable int year, @PathVariable int month) {
        AttendanceStatistics statistics = attendanceStatisticsService.getStatisticsByMonth(userId, year, month);
        return Result.success(statistics);
    }

    // 6. 导出考勤记录
    @GetMapping("/export/attendance")
    public Result<String> exportAttendanceRecords() {
        // 这里可以实现导出功能，例如生成Excel文件
        return Result.success("导出成功");
    }

    // 7. 导出统计报表
    @GetMapping("/export/statistics")
    public Result<String> exportStatistics() {
        // 这里可以实现导出功能，例如生成Excel文件
        return Result.success("导出成功");
    }
}