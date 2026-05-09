package com.furniture.management.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class Role implements Serializable {
    private Long id;
    private String roleName;
    private String roleDesc;
    private Integer status;
    private Long createTime;
    private Long updateTime;
    private List<Permission> permissions;
}