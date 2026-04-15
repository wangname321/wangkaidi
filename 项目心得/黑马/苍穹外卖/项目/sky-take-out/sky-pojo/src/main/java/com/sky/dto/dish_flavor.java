//菜品口味表
package com.sky.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class dish_flavor{

    //主键（自增）
    private Long id;
    //菜品id（逻辑外键）
    private Long dishId;
    //口味名称
    private String name;
    //口味值
    private String value;
}