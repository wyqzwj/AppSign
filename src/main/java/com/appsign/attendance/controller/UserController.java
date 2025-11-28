package com.appsign.attendance.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.appsign.attendance.common.Result;
import com.appsign.attendance.entity.User;
import com.appsign.attendance.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        boolean success = userService.login(user.getUsername(), user.getPassword());
        if (success) {
            return Result.success("登录成功", StpUtil.getTokenInfo());
        } else {
            return Result.error("用户名或密码错误");
        }
    }

    @PostMapping("/logout")
    public Result logout() {
        StpUtil.logout();
        return Result.success("登出成功");
    }

    @GetMapping("/info")
    public Result getUserInfo() {
        Long userId = StpUtil.getLoginIdAsLong();
        User user = userService.getById(userId);
        if (user != null) {
            // 不返回密码
            user.setPassword(null);
            return Result.success("获取成功", user);
        } else {
            return Result.error("用户不存在");
        }
    }

    @PutMapping("/update")
    public Result updateUserInfo(@RequestBody User user) {
        Long userId = StpUtil.getLoginIdAsLong();
        user.setId(userId);
        // 不允许修改用户名和密码
        user.setUsername(null);
        user.setPassword(null);
        boolean success = userService.updateById(user);
        return success ? Result.success("更新成功") : Result.error("更新失败");
    }

    @PutMapping("/updatePassword")
    public Result updatePassword(@RequestBody Map<String, String> params) {
        Long userId = StpUtil.getLoginIdAsLong();
        String oldPassword = params.get("oldPassword");
        String newPassword = params.get("newPassword");
        boolean success = userService.updatePassword(userId, oldPassword, newPassword);
        return success ? Result.success("密码修改成功") : Result.error("原密码错误");
    }
}