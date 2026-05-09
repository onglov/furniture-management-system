package com.furniture.management.service;

import com.furniture.management.entity.Permission;

import java.util.List;

public interface PermissionService {
    Permission getById(Long id);
    List<Permission> getAll();
    boolean create(Permission permission);
    boolean update(Permission permission);
    boolean delete(Long id);
    List<Permission> getByRoleId(Long roleId);
    List<Permission> getByUserId(Long userId);
}