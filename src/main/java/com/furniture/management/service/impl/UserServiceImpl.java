package com.furniture.management.service.impl;

import com.furniture.management.entity.User;
import com.furniture.management.mapper.UserMapper;
import com.furniture.management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User getById(Long id) {
        try {
            return userMapper.selectById(id);
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get user by id: " + e.getMessage());
            return null;
        }
    }

    @Override
    public User getByUsername(String username) {
        System.out.println("DEBUG: UserServiceImpl.getByUsername called with username: " + username);
        try {
            User user = userMapper.selectByUsername(username);
            System.out.println("DEBUG: UserServiceImpl.getByUsername returned: " + (user != null ? user.getUsername() : "null"));
            return user;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get user by username: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<User> getAll() {
        try {
            List<User> users = userMapper.selectAll();
            System.out.println("DEBUG: UserServiceImpl.getAll() - Number of users from database: " + users.size());
            
            // 确保每个用户都有非空的roles列表
            for (User user : users) {
                System.out.println("DEBUG: User found - ID: " + user.getId() + ", Username: " + user.getUsername());
                if (user.getRoles() == null) {
                    user.setRoles(new ArrayList<>());
                    System.out.println("DEBUG: Set empty roles list for user: " + user.getUsername());
                }
            }
            System.out.println("DEBUG: UserServiceImpl.getAll() - Returning " + users.size() + " users");
            return users;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get users from database: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public List<User> getByRoleId(Long roleId) {
        try {
            return userMapper.selectByRoleId(roleId);
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get users by roleId: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public boolean create(User user) {
        try {
            long currentTime = System.currentTimeMillis();
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setCreateTime(currentTime);
            user.setUpdateTime(currentTime);
            user.setStatus(1); // 默认启用状态
            return userMapper.insert(user) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to create user: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(User user) {
        try {
            if (user.getPassword() != null && !user.getPassword().isEmpty()) {
                user.setPassword(passwordEncoder.encode(user.getPassword()));
            }
            user.setUpdateTime(System.currentTimeMillis());
            return userMapper.update(user) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to update user: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Long id) {
        try {
            return userMapper.delete(id) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to delete user: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean assignRoles(Long userId, List<Long> roleIds) {
        try {
            return userMapper.assignRoles(userId, roleIds) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to assign roles: " + e.getMessage());
            return false;
        }
    }
}