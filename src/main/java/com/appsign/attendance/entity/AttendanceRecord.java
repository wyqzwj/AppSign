package com.appsign.attendance.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("attendance_record")
public class AttendanceRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long userId;
    private Date clockInTime;
    private Long clockInLocationId;
    private Double clockInLatitude;
    private Double clockInLongitude;
    private String clockInPhoto;
    private Date clockOutTime;
    private Long clockOutLocationId;
    private Double clockOutLatitude;
    private Double clockOutLongitude;
    private String clockOutPhoto;
    private Date date;
    private String status; // normal, late, early_leave, absent, half_day
    private BigDecimal workHours;
    private String remark;
    private Date createTime;
    private Date updateTime;
}