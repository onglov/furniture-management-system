package com.furniture.management.service;

import com.furniture.management.entity.User;

import java.util.List;

public interface UserService {
    User getById(Long id);
    User getByUsername(String username);
    List<User> getAll();
    List<User> getByRoleId(Long roleId);
    boolean create(User user);
    boolean update(User user);
    boolean delete(Long id);
    boolean assignRoles(Long userId, List<Long> roleIds);
}