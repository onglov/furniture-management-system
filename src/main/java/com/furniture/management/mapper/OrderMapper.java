package com.furniture.management.mapper;

import com.furniture.management.entity.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface OrderMapper {
    Order selectById(Long id);
    Order selectByOrderNo(String orderNo);
    List<Order> selectAll();
    List<Order> selectByUserId(Long userId);
    List<Order> searchOrders(@Param("keyword") String keyword);
    int insert(Order order);
    int update(Order order);
    int delete(Long id);
    int updateStatus(@Param("orderId") Long orderId, @Param("status") Integer status);
}