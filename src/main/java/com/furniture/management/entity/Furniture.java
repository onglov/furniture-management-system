package com.furniture.management.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class Furniture implements Serializable {
    private Long id;
    private String name;
    private String category;
    private String brand;
    private String model;
    private Double price;
    private Integer stock;
    private String description;
    private String imageUrl;
    private Integer status;
    private Long createTime;
    private Long updateTime;
}