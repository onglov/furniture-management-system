package com.furniture.management.service;

import com.furniture.management.entity.FurnitureProduct;

import java.util.List;

public interface FurnitureService {
    FurnitureProduct getById(Long id);
    List<FurnitureProduct> getAll();
    List<FurnitureProduct> getByCategory(String category);
    List<FurnitureProduct> search(String keyword);
    boolean create(FurnitureProduct product);
    boolean update(FurnitureProduct product);
    boolean delete(Long id);
    boolean updateStock(Long id, Integer stock);
}