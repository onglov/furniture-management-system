package com.furniture.management.service;

import com.furniture.management.entity.Announcement;

import java.util.List;

public interface AnnouncementService {
    Announcement getById(Long id);
    List<Announcement> getAll();
    List<Announcement> getByStatus(Integer status);
    boolean create(Announcement announcement);
    boolean update(Announcement announcement);
    boolean delete(Long id);
    boolean updateStatus(Long id, Integer status);
}