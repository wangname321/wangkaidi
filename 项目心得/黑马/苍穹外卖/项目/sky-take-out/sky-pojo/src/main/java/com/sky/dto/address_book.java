//地址表
package com.sky.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class address_book {

    //主键（自增）
    private Long id;
    //用户id（逻辑外键）
    private Long userId;
    //收货人
    private String consignee;
    //性别
    private String sex;
    //手机号
    private String phone;
    //省份编码
    private String provinceCode;
    //省份名称
    private String provinceName;
    //城市编码
    private String cityCode;
    //城市名称
    private String cityName;
    //区县编码
    private String districtCode;
    //区县名称
    private String districtName;
    //详细地址信息（具体到门牌号）
    private String detail;
    //标签（公司，家，学校）
    private String label;
    //是否默认地址（1是 0否）
    private Integer isDefault;
}
