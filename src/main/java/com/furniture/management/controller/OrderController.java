package com.furniture.management.controller;

import com.furniture.management.entity.Order;
import com.furniture.management.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String listOrders(Model model) {
        List<Order> orders = orderService.getAll();
        model.addAttribute("orders", orders);
        model.addAttribute("title", "家具销售管理系统 - 订单管理");
        model.addAttribute("pageTitle", "订单管理");
        model.addAttribute("activeMenu", "order");
        return "orders/list";
    }

    @GetMapping("/detail/{id}")
    public String orderDetail(@PathVariable Long id, Model model) {
        Order order = orderService.getById(id);
        model.addAttribute("order", order);
        model.addAttribute("title", "家具销售管理系统 - 订单详情");
        model.addAttribute("pageTitle", "订单详情");
        model.addAttribute("activeMenu", "order");
        return "orders/detail";
    }

    @GetMapping("/form")
    public String createOrderForm(Model model) {
        model.addAttribute("order", new Order());
        model.addAttribute("title", "家具销售管理系统 - 创建订单");
        model.addAttribute("pageTitle", "创建订单");
        model.addAttribute("activeMenu", "order");
        return "orders/form";
    }

    @GetMapping("/create")
    public String redirectToCreateForm() {
        return "redirect:/order/form";
    }

    @GetMapping("/edit/{id}")
    public String editOrderForm(@PathVariable Long id, Model model) {
        Order order = orderService.getById(id);
        model.addAttribute("order", order);
        model.addAttribute("title", "家具销售管理系统 - 编辑订单");
        model.addAttribute("pageTitle", "编辑订单");
        model.addAttribute("activeMenu", "order");
        return "orders/form";
    }

    @PostMapping
    public String saveOrder(@ModelAttribute Order order) {
        Long currentTime = System.currentTimeMillis();
        normalizeOrder(order, currentTime);

        if (order.getId() == null) {
            order.setCreateTime(currentTime);
            orderService.create(order);
        } else {
            orderService.update(order);
        }
        return "redirect:/order";
    }

    @GetMapping("/delete/{id}")
    public String deleteOrder(@PathVariable Long id) {
        orderService.delete(id);
        return "redirect:/order";
    }

    @GetMapping("/update-status/{id}/{status}")
    public String updateOrderStatus(@PathVariable Long id, @PathVariable Integer status) {
        orderService.updateStatus(id, status);
        return "redirect:/order";
    }

    @GetMapping("/search")
    public String searchOrders(@RequestParam String keyword, Model model) {
        List<Order> orders = orderService.searchOrders(keyword);
        model.addAttribute("orders", orders);
        model.addAttribute("title", "家具销售管理系统 - 订单管理");
        model.addAttribute("pageTitle", "订单管理");
        model.addAttribute("activeMenu", "order");
        return "orders/list";
    }

    private void normalizeOrder(Order order, Long currentTime) {
        order.setUpdateTime(currentTime);
        if (order.getOrderNo() == null || order.getOrderNo().isBlank()) {
            order.setOrderNo("OD" + currentTime);
        }
        if (order.getUserId() == null) {
            order.setUserId(1L);
        }
        if (order.getUserName() == null || order.getUserName().isBlank()) {
            order.setUserName("未知用户");
        }
        if (order.getTotalAmount() == null) {
            order.setTotalAmount(BigDecimal.ZERO);
        }
        if (order.getOrderStatus() == null) {
            order.setOrderStatus(0);
        }
        if (order.getConsignee() == null) {
            order.setConsignee("");
        }
        if (order.getConsigneePhone() == null) {
            order.setConsigneePhone("");
        }
        if (order.getConsigneeAddress() == null) {
            order.setConsigneeAddress("");
        }
        if (order.getPaymentMethod() == null) {
            order.setPaymentMethod("");
        }
        if (order.getRemark() == null) {
            order.setRemark("");
        }
    }
}
