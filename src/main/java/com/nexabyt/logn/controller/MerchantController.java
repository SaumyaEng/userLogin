package com.nexabyt.logn.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.nexabyt.logn.entty.User;
import com.nexabyt.logn.servce.UserService;

@Controller
public class MerchantController {

    private final UserService service;

    public MerchantController(UserService service) {
        this.service = service;
    }

    @GetMapping("/merchant/dashboard")
    public String merchantDashboard(HttpSession session, Model model) {
        User loggedUser = (User) session.getAttribute("loggedUser");
        model.addAttribute("user", loggedUser);
        return "merchant_dashboard";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("merchants", service.getAllMerchants());
        return "admin_dashboard";
    }

    @GetMapping("/admin/changeStatus/{id}/{status}")
    public String changeStatus(@PathVariable Long id, @PathVariable boolean status) {
        service.changeStatus(id, status);
        return "redirect:/admin/dashboard";
    }
}
