package com.sky.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class orders {

    //主键（自增）
    private Long id;
    //订单号
    private String number;
    //订单状态（1待付款 2待接单 3已接单 4派送中 5已完成 6已取消）
    private Integer status;
    //用户id（逻辑外键）
    private Long userId;
    //地址id（逻辑外键）
    private Long addressBookId;
    //下单时间
    private LocalDateTime orderTime;
    //待付款时间
    private LocalDateTime checkoutTime;
    //支付方式（1微信支付 2支付宝支付）
    private Integer payMethod;
    //支付状态（0未支付 1已支付 2退款）
    private Integer payStatus;
    //订单金额
    private BigDecimal amount;
    //备注信息
    private String remark;
    //手机号
    private String phone;
    //详细地址信息
    private String address;
    //用户姓名
    private String userName;
    //收货人
    private String consignee;
    //订单取消原因
    private String cancelReason;
    //拒单原因
    private String rejectionReason;
    //订单取消时间
    private LocalDateTime cancelTime;
    //预计送达时间
    private LocalDateTime estimatedDeliveryTime;
    //配送状态（1立即送出 0选择具体时间）
    private Integer deliveryStatus;
    //送达时间
    private LocalDateTime deliveryTime;
    //打包费
    private Integer packAmount;
    //餐具数量
    private Integer tablewareNumber;
    //餐具数量状态（1按餐量提供 0选择具体数量）
    private Integer tablewareStatus;
}
