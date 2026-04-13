package com.restaurant.controller;

import com.restaurant.model.RestaurantProfile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProfileController {

    @GetMapping("/merchant/profile")
    public String showForm(Model model) {
        model.addAttribute("profile", new RestaurantProfile());
        return "profile";
    }

    @PostMapping("/merchant/update-profile")
    public String updateProfile(RestaurantProfile profile, Model model) {
        System.out.println("Tên quán: " + profile.getName());
        System.out.println("Phone: " + profile.getPhone());
        System.out.println("Active: " + profile.isActive());

        model.addAttribute("profile", profile);
        model.addAttribute("message", "Cập nhật thành công!");
        return "profile";
    }
}