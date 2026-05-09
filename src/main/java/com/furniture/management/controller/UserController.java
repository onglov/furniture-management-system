package com.furniture.management.controller;

import com.furniture.management.entity.User;
import com.furniture.management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String listUsers(Model model) {
        System.out.println("DEBUG: UserController.listUsers() called");
        List<User> users = userService.getAll();
        System.out.println("DEBUG: UserController.listUsers() - Number of users from service: " + users.size());
        model.addAttribute("users", users);
        // 添加模板属性
        model.addAttribute("title", "家具销售管理系统 - 用户管理");
        model.addAttribute("pageTitle", "用户管理");
        model.addAttribute("activeMenu", "user");
        return "users/list";
    }

    @GetMapping("/create")
    public String createUserForm(Model model) {
        model.addAttribute("user", new User());
        // 添加模板属性
        model.addAttribute("title", "家具销售管理系统 - 创建用户");
        model.addAttribute("pageTitle", "创建用户");
        model.addAttribute("activeMenu", "user");
        return "users/form";
    }

    @PostMapping
    public String saveUser(@ModelAttribute User user) {
        if (user.getId() == null) {
            userService.create(user);
        } else {
            userService.update(user);
        }
        return "redirect:/user";
    }

    @GetMapping("/edit/{id}")
    public String editUserForm(@PathVariable Long id, Model model) {
        User user = userService.getById(id);
        if (user == null) {
            // 当用户不存在时，返回一个默认的空用户对象，避免模板渲染null对象导致500错误
            user = new User();
            user.setId(0L);
            user.setUsername("");
            user.setEmail("");
            user.setPhone("");
            user.setStatus(0);
            user.setCreateTime(System.currentTimeMillis());
            user.setUpdateTime(System.currentTimeMillis());
            user.setRoles(new java.util.ArrayList<>());
        }
        model.addAttribute("user", user);
        // 添加模板属性
        model.addAttribute("title", "家具销售管理系统 - 编辑用户");
        model.addAttribute("pageTitle", "编辑用户");
        model.addAttribute("activeMenu", "user");
        return "users/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return "redirect:/user";
    }

    @GetMapping("/detail/{id}")
    public String userDetail(@PathVariable Long id, Model model) {
        User user = userService.getById(id);
        if (user == null) {
            // 当用户不存在时，返回一个默认的空用户对象，避免模板渲染null对象导致500错误
            user = new User();
            user.setId(0L);
            user.setUsername("");
            user.setEmail("");
            user.setPhone("");
            user.setStatus(0);
            user.setCreateTime(System.currentTimeMillis());
            user.setUpdateTime(System.currentTimeMillis());
            user.setRoles(new java.util.ArrayList<>());
        }
        model.addAttribute("user", user);
        // 添加模板属性
        model.addAttribute("title", "家具销售管理系统 - 用户详情");
        model.addAttribute("pageTitle", "用户详情");
        model.addAttribute("activeMenu", "user");
        return "users/detail";
    }
}
