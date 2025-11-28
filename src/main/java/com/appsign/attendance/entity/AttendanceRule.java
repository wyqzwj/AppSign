package com.appsign.attendance.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Time;
import java.util.Date;

@Data
@TableName("attendance_rule")
public class AttendanceRule implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String name;
    private Time startTime;
    private Time endTime;
    private Integer lateThreshold;
    private Integer earlyLeaveThreshold;
    private BigDecimal workHours;
    private String status; // active, inactive
    private Date createTime;
    private Date updateTime;
}