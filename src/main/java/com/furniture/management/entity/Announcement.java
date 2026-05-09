package com.furniture.management.entity;

import lombok.Data;

import java.util.Date;

@Data
public class Announcement {
    private Long id;
    private String title;
    private String content;
    private Long userId;
    private Date createTime;
    private Date updateTime;
    private Integer status;
}
