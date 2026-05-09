package com.furniture.management.controller;

import com.furniture.management.entity.Permission;
import com.furniture.management.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/permission")
public class PermissionController {

    @Autowired
    private PermissionService permissionService;

    @GetMapping
    public String listPermissions(Model model) {
        List<Permission> permissions = permissionService.getAll();
        model.addAttribute("permissions", permissions);
        // 添加模板属性
        model.addAttribute("title", "家具销售管理系统 - 权限管理");
        model.addAttribute("pageTitle", "权限管理");
        model.addAttribute("activeMenu", "permission");
        return "permissions/list";
    }

    @GetMapping("/create")
    public String createPermissionForm(Model model) {
        model.addAttribute("permission", new Permission());
        // 添加模板属性
        model.addAttribute("title", "家具销售管理系统 - 创建权限");
        model.addAttribute("pageTitle", "创建权限");
        model.addAttribute("activeMenu", "permission");
        return "permissions/form";
    }

    @PostMapping
    public String savePermission(@ModelAttribute Permission permission) {
        if (permission.getId() == null) {
            permissionService.create(permission);
        } else {
            permissionService.update(permission);
        }
        return "redirect:/permission";
    }

    @GetMapping("/edit/{id}")
    public String editPermissionForm(@PathVariable Long id, Model model) {
        Permission permission = permissionService.getById(id);
        model.addAttribute("permission", permission);
        // 添加模板属性
        model.addAttribute("title", "家具销售管理系统 - 编辑权限");
        model.addAttribute("pageTitle", "编辑权限");
        model.addAttribute("activeMenu", "permission");
        return "permissions/form";
    }

    @GetMapping("/delete/{id}")
    public String deletePermission(@PathVariable Long id) {
        permissionService.delete(id);
        return "redirect:/permission";
    }
}