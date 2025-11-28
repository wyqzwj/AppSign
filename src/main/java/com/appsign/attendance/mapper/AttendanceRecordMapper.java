package com.appsign.attendance.mapper;

import com.appsign.attendance.entity.AttendanceRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

@Mapper
public interface AttendanceRecordMapper extends BaseMapper<AttendanceRecord> {
    AttendanceRecord selectByUserIdAndDate(@Param("userId") Long userId, @Param("date") Date date);
    List<AttendanceRecord> selectByUserIdAndMonth(@Param("userId") Long userId, @Param("year") int year, @Param("month") int month);
    List<AttendanceRecord> selectByMonth(@Param("year") int year, @Param("month") int month);
}