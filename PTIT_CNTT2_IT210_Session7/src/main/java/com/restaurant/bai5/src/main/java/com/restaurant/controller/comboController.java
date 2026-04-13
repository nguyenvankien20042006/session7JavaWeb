package com.restaurant.controller;

import com.restaurant.model.Combo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.*;

@Controller
@RequestMapping("/merchant/combo")
public class ComboController {

    private static final List<Combo> comboList = new ArrayList<>();

    @ModelAttribute("foods")
    public List<String> getFoods() {
        return Arrays.asList("Trà sữa", "Cơm gà", "Bún bò", "Pizza");
    }


    @GetMapping("/add")
    public String showForm() {
        return "combo-add";
    }


    @PostMapping("/add")
    public String addCombo(
            @RequestParam("name") String name,
            @RequestParam(value = "dishIds", required = false) List<Integer> dishIds,
            @RequestParam("banner") MultipartFile file,
            RedirectAttributes redirectAttributes,
            Model model
    ) {


        if (name == null || name.trim().isEmpty()) {
            model.addAttribute("error", "Tên combo không được trống");
            return "combo-add";
        }

        if (dishIds == null || dishIds.isEmpty()) {
            model.addAttribute("error", "Phải chọn ít nhất 1 món");
            return "combo-add";
        }

        if (file.isEmpty()) {
            model.addAttribute("error", "Phải chọn banner");
            return "combo-add";
        }


        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

        try {
            File dir = new File("C:/RikkeiFood_Temp/");
            if (!dir.exists()) dir.mkdirs();

            File dest = new File(dir, fileName);
            file.transferTo(dest);

            Combo combo = new Combo(name, dishIds, dest.getAbsolutePath());
            comboList.add(combo);

            System.out.println("=== COMBO MỚI ===");
            System.out.println(name);
            System.out.println("Món: " + dishIds);
            System.out.println("TOTAL: " + comboList.size());

        } catch (IOException e) {
            model.addAttribute("error", "Upload lỗi");
            return "combo-add";
        }

        redirectAttributes.addFlashAttribute("success", "Tạo combo thành công!");

        return "redirect:/merchant/combo/list";
    }
    @GetMapping("/list")
    public String showList(Model model) {
        model.addAttribute("combos", comboList);
        return "combo-list";
    }
}