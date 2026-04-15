//分类表
package com.sky.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class category{

    //主键（自增）
    private Long id;
    //分类名称（唯一）
    private String name;
    //分类类型（1菜品分类 2套餐分类）
    private Integer type;
    //排序字段（用于分类数据的排序）
    private Integer sort;
    //状态（1启用 0禁用）
    private Integer status;
    //创建时间
    private LocalDateTime createTime;
    //最后修改时间
    private LocalDateTime updateTime;
    //创建人id
    private Long createUser;
    //最后修改人id
    private Long updateUser;

}