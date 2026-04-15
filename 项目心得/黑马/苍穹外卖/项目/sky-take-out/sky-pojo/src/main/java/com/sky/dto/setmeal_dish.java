//套餐菜品关系表
package com.sky.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class setmeal_dish{

    //主键（自增）
    private Long id;
    //套餐id（逻辑外键）
    private Long setmealId;
    //菜品id（逻辑外键）
    private Long dishId;
    //菜品名称（冗余字段）
    private String name;
    //菜品单价（冗余字段）
    private BigDecimal price;
    //菜品份数
    private Integer copies;

}