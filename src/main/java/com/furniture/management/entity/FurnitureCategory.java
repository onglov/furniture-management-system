package com.furniture.management.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class FurnitureCategory implements Serializable {
    private Long id;
    private String categoryName;
    private String categoryDesc;
    private Integer sort;
    private Integer status;
}