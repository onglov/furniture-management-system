package com.furniture.management.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class FurnitureProduct implements Serializable {
    private Long id;
    private String productName;
    private String productCode;
    private Long categoryId;
    private String categoryName;
    private BigDecimal price;
    private Integer stock;
    private String description;
    private String material;
    private String color;
    private String size;
    private String imageUrl;
    private Integer status;
    private Integer salesVolume;
    private Long createTime;
    private Long updateTime;
}
