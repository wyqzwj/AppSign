package com.appsign.attendance.mapper;

import com.appsign.attendance.entity.AttendanceStatistics;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface AttendanceStatisticsMapper extends BaseMapper<AttendanceStatistics> {
    AttendanceStatistics selectByUserIdAndMonth(@Param("userId") Long userId, @Param("year") int year, @Param("month") int month);
    List<AttendanceStatistics> selectByMonth(@Param("year") int year, @Param("month") int month);
}