package com.furniture.management.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Data
public class Order implements Serializable {
    private Long id;
    private String orderNo;
    private Long userId;
    private String userName;
    private BigDecimal totalAmount;
    private Integer orderStatus;
    private String consignee;
    private String consigneePhone;
    private String consigneeAddress;
    private String paymentMethod;
    private String remark;
    private Long createTime;
    private Long updateTime;
    private List<OrderDetail> orderDetails;
}