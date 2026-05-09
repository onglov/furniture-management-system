package com.furniture.management.mapper;

import com.furniture.management.entity.Permission;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PermissionMapper {
    Permission selectById(Long id);
    List<Permission> selectAll();
    int insert(Permission permission);
    int update(Permission permission);
    int delete(Long id);
    List<Permission> selectByRoleId(Long roleId);
    List<Permission> selectByUserId(Long userId);
}