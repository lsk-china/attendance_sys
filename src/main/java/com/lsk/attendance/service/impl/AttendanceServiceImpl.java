package com.lsk.attendance.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lsk.attendance.mapper.AttendanceRecordMapper;
import com.lsk.attendance.mapper.UserMapper;
import com.lsk.attendance.model.AttendanceRecord;
import com.lsk.attendance.model.User;
import com.lsk.attendance.service.AttendanceService;
import com.lsk.attendance.service.UserService;
import com.lsk.attendance.vision.VisionHelper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.RequestScope;

import java.awt.image.BufferedImage;
import java.util.Date;
import java.util.List;

@Service
public class AttendanceServiceImpl implements AttendanceService {
    @Resource
    private AttendanceRecordMapper attendanceMapper;
    @Resource
    private UserMapper userMapper;
    @Resource
    private VisionHelper visionHelper;

    @Override
    public void addRecord(Integer uid) {
        AttendanceRecord record = new AttendanceRecord();
        record.setUid(uid);
        record.setDatetime(new Date());
        attendanceMapper.insert(record);
    }

    @Override
    public List<AttendanceRecord> queryRecord(Integer uid) {
        return attendanceMapper.selectObjs(new QueryWrapper<AttendanceRecord>().eq("uid", uid));
    }

    @Override
    public void imageAttendanceCheck(BufferedImage img) {
        List<float[]> features = visionHelper.extractFeatures(img);
        for (float[] feature : features) {
            User user = userMapper.queryFace(feature);
            if (user != null) {
                addRecord(user.getId());
            }
        }
    }
}
