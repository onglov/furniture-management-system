package com.furniture.management.controller;

import com.furniture.management.entity.Role;
import com.furniture.management.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping
    public String listRoles(Model model) {
        List<Role> roles = roleService.getAll();
        model.addAttribute("roles", roles);
        // 添加模板属性
        model.addAttribute("title", "家具销售管理系统 - 角色管理");
        model.addAttribute("pageTitle", "角色管理");
        model.addAttribute("activeMenu", "role");
        return "roles/list";
    }

    @GetMapping("/create")
    public String createRoleForm(Model model) {
        model.addAttribute("role", new Role());
        // 添加模板属性
        model.addAttribute("title", "家具销售管理系统 - 创建角色");
        model.addAttribute("pageTitle", "创建角色");
        model.addAttribute("activeMenu", "role");
        return "roles/form";
    }

    @PostMapping
    public String saveRole(@ModelAttribute Role role) {
        if (role.getId() == null) {
            roleService.create(role);
        } else {
            roleService.update(role);
        }
        return "redirect:/role";
    }

    @GetMapping("/edit/{id}")
    public String editRoleForm(@PathVariable Long id, Model model) {
        Role role = roleService.getById(id);
        model.addAttribute("role", role);
        // 添加模板属性
        model.addAttribute("title", "家具销售管理系统 - 编辑角色");
        model.addAttribute("pageTitle", "编辑角色");
        model.addAttribute("activeMenu", "role");
        return "roles/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteRole(@PathVariable Long id) {
        roleService.delete(id);
        return "redirect:/role";
    }

    @GetMapping("/detail/{id}")
    public String roleDetail(@PathVariable Long id, Model model) {
        Role role = roleService.getById(id);
        model.addAttribute("role", role);
        // 添加模板属性
        model.addAttribute("title", "家具销售管理系统 - 角色详情");
        model.addAttribute("pageTitle", "角色详情");
        model.addAttribute("activeMenu", "role");
        return "roles/detail";
    }
}