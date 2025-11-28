package com.appsign.attendance.mapper;

import com.appsign.attendance.entity.AttendanceRule;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AttendanceRuleMapper extends BaseMapper<AttendanceRule> {
    AttendanceRule selectActiveRule();
}