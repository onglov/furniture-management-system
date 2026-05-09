package com.furniture.management.service.impl;

import com.furniture.management.entity.Permission;
import com.furniture.management.mapper.PermissionMapper;
import com.furniture.management.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PermissionServiceImpl implements PermissionService {

    @Autowired
    private PermissionMapper permissionMapper;

    @Override
    public Permission getById(Long id) {
        try {
            return permissionMapper.selectById(id);
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get permission from database: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Permission> getAll() {
        try {
            return permissionMapper.selectAll();
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get permissions from database: " + e.getMessage());
            return new ArrayList<>(); // 返回空列表避免500错误
        }
    }

    @Override
    public List<Permission> getByRoleId(Long roleId) {
        try {
            return permissionMapper.selectByRoleId(roleId);
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get permissions by roleId from database: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<Permission> getByUserId(Long userId) {
        try {
            return permissionMapper.selectByUserId(userId);
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get permissions by userId from database: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public boolean create(Permission permission) {
        try {
            return permissionMapper.insert(permission) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to create permission in database: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Permission permission) {
        try {
            return permissionMapper.update(permission) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to update permission in database: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Long id) {
        try {
            return permissionMapper.delete(id) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to delete permission from database: " + e.getMessage());
            return false;
        }
    }
}
