package com.furniture.management.service;

import com.furniture.management.entity.Order;

import java.util.List;

public interface OrderService {
    Order getById(Long id);
    Order getByOrderNo(String orderNo);
    List<Order> getAll();
    List<Order> getByUserId(Long userId);
    List<Order> searchOrders(String keyword);
    boolean create(Order order);
    boolean update(Order order);
    boolean delete(Long id);
    boolean updateStatus(Long orderId, Integer status);
}