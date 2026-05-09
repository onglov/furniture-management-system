package com.furniture.management.mapper;

import com.furniture.management.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {
    User selectById(Long id);
    User selectByUsername(String username);
    List<User> selectAll();
    int insert(User user);
    int update(User user);
    int delete(Long id);
    List<User> selectByRoleId(Long roleId);
    int assignRoles(@Param("userId") Long userId, @Param("roleIds") List<Long> roleIds);
}