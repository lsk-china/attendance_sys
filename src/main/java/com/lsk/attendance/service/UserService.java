package com.lsk.attendance.service;

import com.lsk.attendance.model.User;

import java.awt.image.BufferedImage;
import java.nio.Buffer;
import java.util.List;

public interface UserService {
    User queryUserByName(String name);
    User queryUserById(Integer id);
    List<User> queryUserByFace(BufferedImage image);
    void setUserFace(BufferedImage image, Integer uid);
    void newUserWithFace(String name, BufferedImage image);
}
