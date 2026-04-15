//员工表
package com.sky.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class employee{

    //主键（自增）
    private Long id;
    //姓名
    private String name;
    //用户名（唯一）
    private String username;
    //密码
    private String password;
    //手机号
    private String phone;
    //性别
    private String sex;
    //身份证号
    private String idNumber;
    //帐号状态（1正常 0锁定）
    private Integer status;
    //创建时间
    private LocalDateTime createTime;
    //修后修改时间
    private LocalDateTime updateTime;
    //创建人id
    private Long createUser;
    //最后修改人id
    private Long updateUser;

}