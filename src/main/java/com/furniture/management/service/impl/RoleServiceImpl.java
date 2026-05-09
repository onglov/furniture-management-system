package com.furniture.management.service.impl;

import com.furniture.management.entity.Role;
import com.furniture.management.mapper.RoleMapper;
import com.furniture.management.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleMapper roleMapper;

    @Override
    public Role getById(Long id) {
        try {
            return roleMapper.selectById(id);
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get role from database: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Role> getAll() {
        try {
            List<Role> roles = roleMapper.selectAll();
            System.out.println("DEBUG: Roles from database: " + (roles != null ? roles.size() : "null"));
            return roles;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get roles from database: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>(); // 返回空列表避免500错误
        }
    }

    @Override
    public boolean create(Role role) {
        try {
            return roleMapper.insert(role) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to create role in database: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Role role) {
        try {
            return roleMapper.update(role) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to update role in database: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Long id) {
        try {
            return roleMapper.delete(id) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to delete role from database: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean assignPermissions(Long roleId, List<Long> permissionIds) {
        try {
            return roleMapper.assignPermissions(roleId, permissionIds) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to assign permissions in database: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Role> getByUserId(Long userId) {
        try {
            return roleMapper.selectByUserId(userId);
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get roles by userId from database: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
