package com.appsign.attendance.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import com.appsign.attendance.entity.User;
import com.appsign.attendance.mapper.UserMapper;
import com.appsign.attendance.service.UserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User getByUsername(String username) {
        return userMapper.selectByUsername(username);
    }

    @Override
    public boolean login(String username, String password) {
        User user = getByUsername(username);
        if (user == null || !password.equals(user.getPassword())) { // 实际项目中应该使用密码加密
            return false;
        }
        // 登录成功，生成token
        StpUtil.login(user.getId());
        return true;
    }

    @Override
    public boolean updatePassword(Long userId, String oldPassword, String newPassword) {
        User user = getById(userId);
        if (user == null || !oldPassword.equals(user.getPassword())) {
            return false;
        }
        user.setPassword(newPassword);
        return updateById(user);
    }
}