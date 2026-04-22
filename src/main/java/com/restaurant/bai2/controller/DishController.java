package com.restaurant.bai2.controller;

import com.restaurant.bai2.model.Dish;
import com.restaurant.bai2.service.DishService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DishController {

    private final DishService dishService = new DishService();

    @GetMapping("/bai2/dishes")
    public String showDishes(Model model) {

        List<Dish> dishes = dishService.getAllDishes();

        model.addAttribute("dishes", dishes);

        return "dish-list";
    }
}
