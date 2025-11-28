package com.appsign.attendance.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("attendance_statistics")
public class AttendanceStatistics implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long userId;
    private Integer year;
    private Integer month;
    private Integer normalDays;
    private Integer lateDays;
    private Integer earlyLeaveDays;
    private Integer absentDays;
    private Integer halfDayDays;
    private BigDecimal totalWorkHours;
    private Date createTime;
    private Date updateTime;
}