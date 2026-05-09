package com.furniture.management.service.impl;

import com.furniture.management.entity.Announcement;
import com.furniture.management.mapper.AnnouncementMapper;
import com.furniture.management.service.AnnouncementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class AnnouncementServiceImpl implements AnnouncementService {

    @Autowired
    private AnnouncementMapper announcementMapper;

    @Override
    public Announcement getById(Long id) {
        return announcementMapper.selectById(id);
    }

    @Override
    public List<Announcement> getAll() {
        try {
            return announcementMapper.selectAll();
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get announcements from database: " + e.getMessage());
            return new java.util.ArrayList<>();
        }
    }

    @Override
    public List<Announcement> getByStatus(Integer status) {
        try {
            // 先获取所有公告，然后在内存中过滤
            List<Announcement> allAnnouncements = announcementMapper.selectAll();
            List<Announcement> filtered = new java.util.ArrayList<>();
            for (Announcement announcement : allAnnouncements) {
                if (announcement.getStatus().equals(status)) {
                    filtered.add(announcement);
                }
            }
            return filtered;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get announcements by status from database: " + e.getMessage());
            return new java.util.ArrayList<>();
        }
    }

    @Override
    public boolean create(Announcement announcement) {
        try {
            Date now = new Date();
            announcement.setCreateTime(now);
            announcement.setUpdateTime(now);
            return announcementMapper.insert(announcement) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to create announcement: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Announcement announcement) {
        try {
            announcement.setUpdateTime(new Date());
            return announcementMapper.update(announcement) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to update announcement: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(Long id) {
        try {
            return announcementMapper.delete(id) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to delete announcement: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateStatus(Long id, Integer status) {
        try {
            // 使用现有的update方法实现状态更新
            Announcement announcement = getById(id);
            if (announcement != null) {
                announcement.setStatus(status);
                return announcementMapper.update(announcement) > 0;
            }
            return false;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to update announcement status: " + e.getMessage());
            return false;
        }
    }
}
