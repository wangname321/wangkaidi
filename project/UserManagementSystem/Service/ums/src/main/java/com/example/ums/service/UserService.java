package com.example.ums.service;

import java.util.List;

import com.example.ums.entity.User;

public interface UserService {
     /**
     * 查询所有用户
     */
    List<User> listUsers();

    /**
     * 新增用户
     */
    User createUser(User user);

    /**
     * 更新用户
     */
    User updateUser(Long id, User user);

    /**
     * 删除用户
     */
    void deleteUser(Long id);

    /**
     * 用户登录
     */
    String login(String username, String password);
}
