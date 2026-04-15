//订单明细表
package com.sky.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class order_detail{
    //主键（自增）
    private Long id;
    //商品名称
    private String name;
    //商品图片路径
    private String image;
    //订单id（逻辑外键）
    private Long orderId;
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
}