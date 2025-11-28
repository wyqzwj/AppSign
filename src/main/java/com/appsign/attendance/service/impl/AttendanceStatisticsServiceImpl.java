package com.appsign.attendance.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.idev.excel.FastExcel;
import com.appsign.attendance.entity.AttendanceRecord;
import com.appsign.attendance.entity.AttendanceStatistics;
import com.appsign.attendance.mapper.AttendanceRecordMapper;
import com.appsign.attendance.mapper.AttendanceStatisticsMapper;
import com.appsign.attendance.service.AttendanceStatisticsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class AttendanceStatisticsServiceImpl extends ServiceImpl<AttendanceStatisticsMapper, AttendanceStatistics> implements AttendanceStatisticsService {

    @Autowired
    private AttendanceRecordMapper attendanceRecordMapper;

    @Autowired
    private AttendanceStatisticsMapper statisticsMapper;

    @Override
    public AttendanceStatistics getStatisticsByMonth(Long userId, int year, int month) {
        return statisticsMapper.selectByUserIdAndMonth(userId, year, month);
    }

    @Override
    public void generateStatistics(int year, int month) {
        // 生成该月份第一天和最后一天
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.YEAR, year);
        calendar.set(Calendar.MONTH, month - 1);
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        Date firstDay = calendar.getTime();
        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
        Date lastDay = calendar.getTime();

        // 获取该月份所有考勤记录
        List<AttendanceRecord> records = attendanceRecordMapper.selectByMonth(year, month);

        // 按用户分组统计
        Map<Long, List<AttendanceRecord>> userRecordsMap = new HashMap<>();
        for (AttendanceRecord record : records) {
            userRecordsMap.computeIfAbsent(record.getUserId(), k -> new ArrayList<>()).add(record);
        }

        // 生成统计数据
        for (Map.Entry<Long, List<AttendanceRecord>> entry : userRecordsMap.entrySet()) {
            Long userId = entry.getKey();
            List<AttendanceRecord> userRecords = entry.getValue();

            // 统计各种状态的天数
            int normalDays = 0;
            int lateDays = 0;
            int earlyLeaveDays = 0;
            int absentDays = 0;
            BigDecimal totalWorkHours = BigDecimal.ZERO;

            for (AttendanceRecord record : userRecords) {
                switch (record.getStatus()) {
                    case "normal":
                        normalDays++;
                        break;
                    case "late":
                        lateDays++;
                        break;
                    case "early_leave":
                        earlyLeaveDays++;
                        break;
                }

                if (record.getWorkHours() != null) {
                    totalWorkHours = totalWorkHours.add(record.getWorkHours());
                }
            }

            // 计算缺勤天数（假设工作日为周一到周五）
            int workDays = calculateWorkDays(year, month);
            absentDays = workDays - userRecords.size();

            // 保存统计结果
            AttendanceStatistics statistics = new AttendanceStatistics();
            statistics.setUserId(userId);
            statistics.setYear(year);
            statistics.setMonth(month);
            statistics.setNormalDays(normalDays);
            statistics.setLateDays(lateDays);
            statistics.setEarlyLeaveDays(earlyLeaveDays);
            statistics.setAbsentDays(absentDays);
            statistics.setTotalWorkHours(totalWorkHours);
            statistics.setCreateTime(new Date());

            // 先查询是否已存在该月份的统计数据
            AttendanceStatistics existing = statisticsMapper.selectByUserIdAndMonth(userId, year, month);
            if (existing != null) {
                statistics.setId(existing.getId());
                updateById(statistics);
            } else {
                save(statistics);
            }
        }
    }

    @Override
    public void exportStatistics(HttpServletResponse response, int year, int month) throws IOException {
        // 查询该月份所有统计数据
        List<AttendanceStatistics> statisticsList = statisticsMapper.selectByMonth(year, month);

        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode(year + "年" + month + "月考勤统计", "UTF-8");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

        // 使用FastExcel导出
        FastExcel.write(response.getOutputStream(), AttendanceStatistics.class)
                .sheet("考勤统计")
                .doWrite(statisticsList);
    }

    /**
     * 计算指定月份的工作日天数（周一到周五）
     */
    private int calculateWorkDays(int year, int month) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.YEAR, year);
        calendar.set(Calendar.MONTH, month - 1);
        calendar.set(Calendar.DAY_OF_MONTH, 1);

        int daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        int workDays = 0;

        for (int i = 1; i <= daysInMonth; i++) {
            calendar.set(Calendar.DAY_OF_MONTH, i);
            int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
            if (dayOfWeek != Calendar.SATURDAY && dayOfWeek != Calendar.SUNDAY) {
                workDays++;
            }
        }

        return workDays;
    }
}