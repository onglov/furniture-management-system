package com.furniture.management.mapper;

import com.furniture.management.entity.Announcement;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AnnouncementMapper {
    Announcement selectById(Long id);
    List<Announcement> selectAll();
    int insert(Announcement announcement);
    int update(Announcement announcement);
    int delete(Long id);
    List<Announcement> selectActive();
}