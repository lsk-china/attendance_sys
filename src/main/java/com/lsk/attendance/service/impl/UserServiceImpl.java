package com.lsk.attendance.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.lsk.attendance.mapper.UserMapper;
import com.lsk.attendance.model.User;
import com.lsk.attendance.service.UserService;
import com.lsk.attendance.vision.VisionHelper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Resource
    private UserMapper userMapper;

    @Resource
    private VisionHelper visionHelper;

    @Override
    public User queryUserByName(String name) {
        return userMapper.selectOne(new QueryWrapper<User>().eq("name", name));
    }

    @Override
    public User queryUserById(Integer id) {
        return userMapper.selectById(id);
    }

    @Override
    public List<User> queryUserByFace(BufferedImage image) {
        List<float[]> features = visionHelper.extractFeatures(image);
        List<User> result = new ArrayList<>();
        for (float[] feature : features) {
            User user = userMapper.queryFace(feature);
            result.add(user);
        }
        return result;
    }

    @Override
    public void setUserFace(BufferedImage image, Integer uid) {
        List<float[]> features = visionHelper.extractFeatures(image);
        if (features.size() != 1) {
            throw new RuntimeException("Image should only contain one face");
        }
        User newUser = new User();
        newUser.setId(uid);
        newUser.setFace(features.get(0));
        userMapper.updateById(newUser);
    }

    @Override
    public void newUserWithFace(String name, BufferedImage image) {
        List<float[]> features = visionHelper.extractFeatures(image);
        if (features.size() != 1) {
            throw new RuntimeException("Image should only contain one face");
        }
        User newUser = new User();
        newUser.setName(name);
        newUser.setFace(features.get(0));
        userMapper.insert(newUser);
    }
}
