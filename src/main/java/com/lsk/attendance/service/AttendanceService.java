package com.lsk.attendance.service;

import com.lsk.attendance.model.AttendanceRecord;
import com.lsk.attendance.model.User;

import java.awt.image.BufferedImage;
import java.nio.Buffer;
import java.util.List;

public interface AttendanceService {
    void addRecord(Integer uid);
    List<AttendanceRecord> queryRecord(Integer uid);
    void imageAttendanceCheck(BufferedImage img);
}
