package com.furniture.management.service;

import com.furniture.management.entity.Role;

import java.util.List;

public interface RoleService {
    Role getById(Long id);
    List<Role> getAll();
    boolean create(Role role);
    boolean update(Role role);
    boolean delete(Long id);
    boolean assignPermissions(Long roleId, List<Long> permissionIds);
    List<Role> getByUserId(Long userId);
}