package com.appsign.attendance.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("attendance_location")
public class AttendanceLocation implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String name;
    private String address;
    private Double latitude;
    private Double longitude;
    private Integer radius;
    private String status; // active, inactive
    private Date createTime;
    private Date updateTime;
}