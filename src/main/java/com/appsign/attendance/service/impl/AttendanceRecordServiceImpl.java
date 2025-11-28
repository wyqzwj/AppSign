package com.appsign.attendance.service.impl;

import com.appsign.attendance.entity.AttendanceRecord;
import com.appsign.attendance.entity.AttendanceRule;
import com.appsign.attendance.mapper.AttendanceRecordMapper;
import com.appsign.attendance.service.AttendanceLocationService;
import com.appsign.attendance.service.AttendanceRecordService;
import com.appsign.attendance.service.AttendanceRuleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class AttendanceRecordServiceImpl extends ServiceImpl<AttendanceRecordMapper, AttendanceRecord> implements AttendanceRecordService {

    @Autowired
    private AttendanceLocationService locationService;

    @Autowired
    private AttendanceRuleService ruleService;

    @Override
    public boolean clockIn(Long userId, Double latitude, Double longitude, String photoPath) {
        // 验证位置是否在打卡范围内
        if (!locationService.isWithinRange(latitude, longitude)) {
            return false;
        }

        Date now = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(now);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        Date today = calendar.getTime();

        // 查询今天是否已经签到
        AttendanceRecord record = baseMapper.selectByUserIdAndDate(userId, today);
        if (record == null) {
            record = new AttendanceRecord();
            record.setUserId(userId);
            record.setDate(today);
        } else if (record.getClockInTime() != null) {
            // 已经签到过
            return false;
        }

        // 设置签到信息
        record.setClockInTime(now);
        record.setClockInLatitude(latitude);
        record.setClockInLongitude(longitude);
        record.setClockInPhoto(photoPath);

        // 判断是否迟到
        AttendanceRule rule = ruleService.getActiveRule();
        if (rule != null) {
            Calendar ruleCalendar = Calendar.getInstance();
            ruleCalendar.setTime(today);
            ruleCalendar.set(Calendar.HOUR_OF_DAY, rule.getStartTime().getHours());
            ruleCalendar.set(Calendar.MINUTE, rule.getStartTime().getMinutes() + rule.getLateThreshold());
            Date lateThresholdTime = ruleCalendar.getTime();

            if (now.after(lateThresholdTime)) {
                record.setStatus("late");
            } else {
                record.setStatus("normal");
            }
        } else {
            record.setStatus("normal");
        }

        return saveOrUpdate(record);
    }

    @Override
    public boolean clockOut(Long userId, Double latitude, Double longitude, String photoPath) {
        // 验证位置是否在打卡范围内
        if (!locationService.isWithinRange(latitude, longitude)) {
            return false;
        }

        Date now = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(now);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        Date today = calendar.getTime();

        // 查询今天的签到记录
        AttendanceRecord record = baseMapper.selectByUserIdAndDate(userId, today);
        if (record == null || record.getClockInTime() == null) {
            // 没有签到记录
            return false;
        } else if (record.getClockOutTime() != null) {
            // 已经签退过
            return false;
        }

        // 设置签退信息
        record.setClockOutTime(now);
        record.setClockOutLatitude(latitude);
        record.setClockOutLongitude(longitude);
        record.setClockOutPhoto(photoPath);

        // 计算工作时长
        long diff = now.getTime() - record.getClockInTime().getTime();
        BigDecimal workHours = BigDecimal.valueOf(diff / (1000.0 * 60 * 60)).setScale(1, BigDecimal.ROUND_HALF_UP);
        record.setWorkHours(workHours);

        // 判断是否早退
        AttendanceRule rule = ruleService.getActiveRule();
        if (rule != null) {
            Calendar ruleCalendar = Calendar.getInstance();
            ruleCalendar.setTime(today);
            ruleCalendar.set(Calendar.HOUR_OF_DAY, rule.getEndTime().getHours());
            ruleCalendar.set(Calendar.MINUTE, rule.getEndTime().getMinutes() - rule.getEarlyLeaveThreshold());
            Date earlyLeaveThresholdTime = ruleCalendar.getTime();

            if (now.before(earlyLeaveThresholdTime)) {
                record.setStatus("early_leave");
            }
        }

        return updateById(record);
    }

    @Override
    public AttendanceRecord getTodayRecord(Long userId) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        Date today = calendar.getTime();
        return baseMapper.selectByUserIdAndDate(userId, today);
    }

    @Override
    public List<AttendanceRecord> getRecordsByMonth(Long userId, int year, int month) {
        return baseMapper.selectByUserIdAndMonth(userId, year, month);
    }

    @Override
    public List<AttendanceRecord> getAllRecordsByMonth(int year, int month) {
        return baseMapper.selectByMonth(year, month);
    }
}