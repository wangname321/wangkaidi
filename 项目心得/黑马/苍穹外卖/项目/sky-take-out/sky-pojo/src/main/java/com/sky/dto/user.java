//用户表
package com.sky.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class user{

    //主键（自增）
    private Long id;
    //微信用户的唯一标识
    private String openid;
    //用户姓名
    private String name;
    //手机号
    private String phone;
    //性别
    private String sex;
    //身份证号
    private String idNumber;
    //微信用户头像路径
    private String avatar;
    //注册时间
    private LocalDateTime createTime;
}