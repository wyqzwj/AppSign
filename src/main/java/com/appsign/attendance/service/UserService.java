package com.appsign.attendance.service;

import com.appsign.attendance.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

public interface UserService extends IService<User> {
    User getByUsername(String username);
    boolean login(String username, String password);
    boolean updatePassword(Long userId, String oldPassword, String newPassword);
}