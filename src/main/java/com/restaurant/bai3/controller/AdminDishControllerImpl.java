package com.restaurant.bai3.controller;

import com.common.models.Dish;
import com.restaurant.bai3.service.AdminDishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/bai3")
public class AdminDishControllerImpl {
    @Autowired
    private AdminDishService adminDishService;

    @GetMapping("/edit/{id}")
    public String showEditPage(@PathVariable("id") Integer id, Model model, RedirectAttributes ra) {

        Dish dish = adminDishService.findById(id);

        if (dish == null) {
            ra.addFlashAttribute("errorMessage", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/bai3/dishes";
        }

        model.addAttribute("dish", dish);
        return "edit-dish";
    }

    @PostMapping("/update")
    public String updateDish(@ModelAttribute("dish") Dish dish, RedirectAttributes ra) {

        System.out.println("get edit: " + dish.getName());

        ra.addFlashAttribute("successMessage", "Cập nhật món ăn thành công!");
        return "redirect:/bai2/dishes";
    }


    @GetMapping("/dishes")
    public String showList(Model model) {
        model.addAttribute("dishes", adminDishService.getAll());
        return "dish-list";
    }
}
