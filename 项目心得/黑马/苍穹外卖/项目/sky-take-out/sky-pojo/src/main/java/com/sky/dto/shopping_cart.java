//购物车表
package com.sky.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class shopping_cart {

    //主键（自增）
    private Long id;
    //商品名称
    private String name;
    //商品图片路径
    private String image;
    //用户id（逻辑外键）
    private Long userId;
    //菜品id（逻辑外键）
    private Long dishId;
    //套餐id（逻辑外键）
    private Long setmealId;
    //菜品口味
    private String dishFlavor;
    //商品数量
    private Integer number;
    //商品单价
    private BigDecimal amount;
    //创建时间
    private LocalDateTime createTime;
}
