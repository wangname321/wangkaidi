package com.example.auth.service;

import org.springframework.stereotype.Service;

import com.example.auth.exception.AuthException;
import com.example.auth.mapper.UserMapper;
import com.example.auth.model.User;
import com.example.auth.util.PasswordUtil;

@Service
public class AuthService {

    private final UserMapper userMapper;

    public AuthService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public String login(String username, String password) {
        User user = userMapper.findByUsername(username);

        if (user == null) {
            throw new AuthException("username", "用户不存在");
        }

        if (!PasswordUtil.matches(password, user.getPasswordHash())) {
            throw new AuthException("password", "密码错误");
        }

         // ✅ 登录成功 → 返回 token（临时）
        return "mock-token-" + user.getId();
    }
}
