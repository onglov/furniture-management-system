package com.furniture.management.service.impl;

import com.furniture.management.entity.FurnitureProduct;
import com.furniture.management.mapper.FurnitureMapper;
import com.furniture.management.service.FurnitureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FurnitureServiceImpl implements FurnitureService {

    @Autowired
    private FurnitureMapper furnitureMapper;

    @Override
    public FurnitureProduct getById(Long id) {
        try {
            return furnitureMapper.selectById(id);
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get furniture by id: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<FurnitureProduct> getAll() {
        try {
            return furnitureMapper.selectAll();
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get all furniture: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<FurnitureProduct> getByCategory(String category) {
        try {
            return furnitureMapper.selectByCategory(category);
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get furniture by category: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<FurnitureProduct> search(String keyword) {
        try {
            return furnitureMapper.search(keyword);
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to search furniture: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public boolean create(FurnitureProduct furnitureProduct) {
        try {
            normalizeForSave(furnitureProduct, true);
            return furnitureMapper.insert(furnitureProduct) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to create furniture: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(FurnitureProduct furnitureProduct) {
        try {
            normalizeForSave(furnitureProduct, false);
            return furnitureMapper.update(furnitureProduct) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to update furniture: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Long id) {
        try {
            return furnitureMapper.delete(id) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to delete furniture: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateStock(Long furnitureId, Integer stock) {
        try {
            return furnitureMapper.updateStock(furnitureId, stock) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to update furniture stock: " + e.getMessage());
            return false;
        }
    }

    private void normalizeForSave(FurnitureProduct product, boolean create) {
        long currentTime = System.currentTimeMillis();
        if (create) {
            product.setCreateTime(currentTime);
        }
        product.setUpdateTime(currentTime);

        if (product.getProductCode() == null || product.getProductCode().isBlank()) {
            product.setProductCode("FP" + (create ? currentTime : product.getId()));
        }
        if (product.getCategoryId() == null) {
            product.setCategoryId(1L);
        }
        if (product.getImageUrl() == null) {
            product.setImageUrl("");
        }
        if (product.getStatus() == null) {
            product.setStatus(1);
        }
        if (product.getSalesVolume() == null) {
            product.setSalesVolume(0);
        }
    }
}
