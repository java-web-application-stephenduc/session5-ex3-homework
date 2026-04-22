package com.restaurant.bai2.controller;
import com.common.models.Dish;
import com.restaurant.bai2.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;

@Controller
@RequestMapping("/bai2")
public class DishController {

    @Autowired
    private DishService dishService;

    @GetMapping("/dishes")
    public String showDishList(Model model) {
        List<Dish> dishes = dishService.getDishes();
        System.out.println("DEBUG: So luong mon an nhan duoc: " + (dishes != null ? dishes.size() : "null"));
        model.addAttribute("dishes", dishes);

        return "dish-list";
    }
}