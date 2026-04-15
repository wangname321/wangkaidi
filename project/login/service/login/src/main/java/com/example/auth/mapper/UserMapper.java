package com.example.auth.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.example.auth.model.User;

@Mapper
public interface UserMapper {

    User findByUsername(String username);
}