package com.furniture.management.mapper;

import com.furniture.management.entity.FurnitureCategory;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FurnitureCategoryMapper {
    FurnitureCategory selectById(Long id);
    List<FurnitureCategory> selectAll();
    int insert(FurnitureCategory category);
    int update(FurnitureCategory category);
    int delete(Long id);
}