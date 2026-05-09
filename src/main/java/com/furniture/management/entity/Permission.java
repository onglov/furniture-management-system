package com.furniture.management.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class Permission implements Serializable {
    private Long id;
    private String permName;
    private String permCode;
    private String url;
    private Integer type;
    private Long parentId;
    private String icon;
    private Integer sort;
    private Long createTime;
    private Long updateTime;
}