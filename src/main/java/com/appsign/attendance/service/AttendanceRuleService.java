package com.appsign.attendance.service;

import com.appsign.attendance.entity.AttendanceRule;
import com.baomidou.mybatisplus.extension.service.IService;

public interface AttendanceRuleService extends IService<AttendanceRule> {
    AttendanceRule getActiveRule();
}