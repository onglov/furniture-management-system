package com.furniture.management.mapper;

import com.furniture.management.entity.FurnitureProduct;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface FurnitureMapper {
    FurnitureProduct selectById(Long id);
    List<FurnitureProduct> selectAll();
    List<FurnitureProduct> selectByCategory(String category);
    List<FurnitureProduct> search(@Param("keyword") String keyword);
    int insert(FurnitureProduct furniture);
    int update(FurnitureProduct furniture);
    int delete(Long id);
    int updateStock(@Param("id") Long id, @Param("stock") Integer stock);
}