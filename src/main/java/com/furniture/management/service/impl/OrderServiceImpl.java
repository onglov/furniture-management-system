package com.furniture.management.service.impl;

import com.furniture.management.entity.Order;
import com.furniture.management.mapper.OrderMapper;
import com.furniture.management.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Override
    public Order getById(Long id) {
        try {
            return orderMapper.selectById(id);
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get order by id: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Order getByOrderNo(String orderNo) {
        try {
            return orderMapper.selectByOrderNo(orderNo);
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get order by orderNo: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Order> getAll() {
        try {
            return orderMapper.selectAll();
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get all orders: " + e.getMessage());
            return new java.util.ArrayList<>();
        }
    }

    @Override
    public List<Order> getByUserId(Long userId) {
        try {
            return orderMapper.selectByUserId(userId);
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to get orders by userId: " + e.getMessage());
            return new java.util.ArrayList<>();
        }
    }

    @Override
    public boolean create(Order order) {
        try {
            return orderMapper.insert(order) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to create order: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Order order) {
        try {
            return orderMapper.update(order) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to update order: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(Long id) {
        try {
            return orderMapper.delete(id) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to delete order: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateStatus(Long orderId, Integer status) {
        try {
            return orderMapper.updateStatus(orderId, status) > 0;
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to update order status: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Order> searchOrders(String keyword) {
        try {
            return orderMapper.searchOrders(keyword);
        } catch (Exception e) {
            System.out.println("DEBUG: Failed to search orders: " + e.getMessage());
            return new java.util.ArrayList<>();
        }
    }
}
