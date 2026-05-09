package com.furniture.management.controller;

import com.furniture.management.service.UserService;
import com.furniture.management.service.FurnitureService;
import com.furniture.management.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private FurnitureService furnitureService;
    
    @Autowired
    private OrderService orderService;

    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // 获取实时统计数据
        long totalUsers = userService.getAll().size();
        long totalFurniture = furnitureService.getAll().size();
        long totalOrders = orderService.getAll().size();
        
        // 今日销售额暂时使用固定值，后续可以添加查询方法
        double todaySales = 5000.0;
        
        // 将数据添加到模型中
        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("totalFurniture", totalFurniture);
        model.addAttribute("totalOrders", totalOrders);
        model.addAttribute("todaySales", todaySales);
        
        // 添加模板属性
        model.addAttribute("title", "家具销售管理系统 - 首页");
        model.addAttribute("pageTitle", "首页");
        model.addAttribute("activeMenu", "dashboard");
        
        return "dashboard";
    }
}