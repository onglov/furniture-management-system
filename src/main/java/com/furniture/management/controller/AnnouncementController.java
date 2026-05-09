package com.furniture.management.controller;

import com.furniture.management.entity.Announcement;
import com.furniture.management.service.AnnouncementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/announcement")
public class AnnouncementController {

    @Autowired
    private AnnouncementService announcementService;

    @GetMapping
    public String listAnnouncements(Model model) {
        List<Announcement> announcements = announcementService.getAll();
        model.addAttribute("announcements", announcements);
        return "announcements/list";
    }

    @GetMapping("/create")
    public String createAnnouncementForm(Model model) {
        model.addAttribute("announcement", new Announcement());
        return "announcements/form";
    }
    
    @GetMapping("/form")
    public String formRedirect() {
        // 重定向到正确的创建公告路径
        return "redirect:/announcement/create";
    }
    
    @GetMapping("/form/{id}")
    public String formWithIdRedirect(@PathVariable Long id) {
        // 重定向到正确的编辑公告路径
        return "redirect:/announcement/edit/" + id;
    }

    @PostMapping
    public String saveAnnouncement(@ModelAttribute Announcement announcement) {
        // 设置发布用户ID（当前使用硬编码的admin用户ID=1）
        announcement.setUserId(1L);
        if (announcement.getId() == null) {
            announcementService.create(announcement);
        } else {
            announcementService.update(announcement);
        }
        return "redirect:/announcement";
    }

    @GetMapping("/edit/{id}")
    public String editAnnouncementForm(@PathVariable Long id, Model model) {
        Announcement announcement = announcementService.getById(id);
        model.addAttribute("announcement", announcement);
        return "announcements/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteAnnouncement(@PathVariable Long id) {
        announcementService.delete(id);
        return "redirect:/announcement";
    }

    @GetMapping("/detail/{id}")
    public String announcementDetail(@PathVariable Long id, Model model) {
        Announcement announcement = announcementService.getById(id);
        model.addAttribute("announcement", announcement);
        return "announcements/detail";
    }

    @GetMapping("/update-status/{id}/{status}")
    public String updateAnnouncementStatus(@PathVariable Long id, @PathVariable Integer status) {
        announcementService.updateStatus(id, status);
        return "redirect:/announcement";
    }
}