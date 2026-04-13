package com.restaurant.controller;

import com.restaurant.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.*;

@Controller
@RequestMapping("/merchant/food")
public class FoodController {

    private static final List<Food> foodList = new ArrayList<>();


    @ModelAttribute("categories")
    public List<String> getCategories() {
        return Arrays.asList("Khai vị", "Món chính", "Đồ uống", "Tráng miệng");
    }


    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("food", new Food());
        return "food-add";
    }


    @PostMapping("/add")
    public String addFood(
            @ModelAttribute Food food,
            @RequestParam("image") MultipartFile file,
            RedirectAttributes redirectAttributes,
            Model model
    ) {


        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng chọn ảnh!");
            return "food-add";
        }

        String originalName = file.getOriginalFilename();

        if (originalName == null ||
                !(originalName.toLowerCase().endsWith(".jpg") ||
                        originalName.toLowerCase().endsWith(".jpeg") ||
                        originalName.toLowerCase().endsWith(".png"))) {

            model.addAttribute("error", "Chỉ chấp nhận .jpg, .jpeg, .png");
            return "food-add";
        }

        if (food.getPrice() < 0) {
            model.addAttribute("error", "Giá phải >= 0");
            return "food-add";
        }

        String uniqueName = System.currentTimeMillis() + "_" + originalName;



        try {
            String uploadDir = "C:/RikkeiFood_Temp/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            File dest = new File(uploadDir + uniqueName);
            file.transferTo(dest);

            food.setImagePath(dest.getAbsolutePath());

        } catch (IOException e) {
            model.addAttribute("error", "Upload thất bại!");
            return "food-add";
        }


        foodList.add(food);

        System.out.println("=== MÓN MỚI ===");
        System.out.println(food.getName());
        System.out.println("TOTAL: " + foodList.size());


        redirectAttributes.addFlashAttribute("success", "Thêm thành công!");

        // truyền index để lấy lại object
        return "redirect:/merchant/food/detail?id=" + (foodList.size() - 1);
    }

    @GetMapping("/detail")
    public String showDetail(
            @RequestParam("id") int id,
            Model model
    ) {

        if (id < 0 || id >= foodList.size()) {
            return "redirect:/merchant/food/add";
        }

        model.addAttribute("food", foodList.get(id));
        return "food-detail";
    }
}