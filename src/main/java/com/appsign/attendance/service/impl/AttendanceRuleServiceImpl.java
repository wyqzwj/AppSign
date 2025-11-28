package com.appsign.attendance.service.impl;

import com.appsign.attendance.entity.AttendanceRule;
import com.appsign.attendance.mapper.AttendanceRuleMapper;
import com.appsign.attendance.service.AttendanceRuleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class AttendanceRuleServiceImpl extends ServiceImpl<AttendanceRuleMapper, AttendanceRule> implements AttendanceRuleService {

    @Override
    public AttendanceRule getActiveRule() {
        return baseMapper.selectActiveRule();
    }
}