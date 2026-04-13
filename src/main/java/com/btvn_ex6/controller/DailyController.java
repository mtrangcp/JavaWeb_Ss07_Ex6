package com.btvn_ex6.controller;

import com.btvn_ex6.model.dto.DailyDishDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/daily")
public class DailyController {

    @ModelAttribute("categoryList")
    public List<String> populateCategories() {
        return Arrays.asList("Món Nướng", "Món Xào", "Món Lẩu", "Tráng Miệng");
    }

    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("dailyDish", new DailyDishDTO());
        return "daily-special";
    }

    @PostMapping("/save")
    public String saveDish(@ModelAttribute("dailyDish") DailyDishDTO dailyDish, Model model) {

        MultipartFile file = dailyDish.getBannerFile();
        if (file == null || file.isEmpty()) {
            model.addAttribute("errorMsg", "Lỗi: Bạn chưa chọn ảnh banner! Vui lòng chọn một ảnh để tiếp tục.");
            return "daily-special";
        }

        String originalFileName = file.getOriginalFilename();
        System.out.println("Tên món: " + dailyDish.getName());
        System.out.println("Danh mục: " + dailyDish.getCategory());
        System.out.println("File ảnh upload: " + originalFileName);

        return "redirect:/daily/success";
    }

    @GetMapping("/success")
    public String showSuccess() {
        return "success";
    }
}
