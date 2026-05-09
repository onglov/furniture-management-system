package com.furniture.management.mapper;

import com.furniture.management.entity.FurnitureProduct;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface FurnitureProductMapper {
    FurnitureProduct selectById(Long id);
    List<FurnitureProduct> selectAll();
    List<FurnitureProduct> selectByCategoryId(Long categoryId);
    List<FurnitureProduct> search(@Param("keyword") String keyword);
    int insert(FurnitureProduct product);
    int update(FurnitureProduct product);
    int delete(Long id);
    int updateStock(@Param("productId") Long productId, @Param("quantity") Integer quantity);
    int updateSalesVolume(@Param("productId") Long productId, @Param("quantity") Integer quantity);
}