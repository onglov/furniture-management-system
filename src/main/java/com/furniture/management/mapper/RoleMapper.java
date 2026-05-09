package com.furniture.management.mapper;

import com.furniture.management.entity.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface RoleMapper {
    Role selectById(Long id);
    List<Role> selectAll();
    int insert(Role role);
    int update(Role role);
    int delete(Long id);
    List<Role> selectByUserId(Long userId);
    int assignPermissions(@Param("roleId") Long roleId, @Param("permissionIds") List<Long> permissionIds);
}