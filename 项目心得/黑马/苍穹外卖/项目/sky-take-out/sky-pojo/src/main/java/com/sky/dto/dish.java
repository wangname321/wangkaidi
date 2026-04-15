//菜品表
package com.sky.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class dish{
    
    //主键（自增）
    private Long id;
    //菜品名称（唯一）
    private String name;
    //分类id（逻辑外键）
    private Long categoryId;
    //菜品价格
    private BigDecimal price;
    //图片路径
    private String image;
    //菜品描述
    private String description;
    //售卖状态（1起售 0停售）
    private Integer status;
    //创建时间）
    private LocalDateTime createTime;
    //最后修改时间
    private LocalDateTime updateTime;
    //创建人id
    private Long createUser;
    //最后修改人id
    private Long updateUser;

}