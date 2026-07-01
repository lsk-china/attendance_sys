package com.lsk.attendance.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("attendance_record")
public class AttendanceRecord {
    @TableId("id")
    private Integer id;

    @TableField("userid")
    private Integer uid;

    @TableField("datetime")
    private Date datetime;
}

