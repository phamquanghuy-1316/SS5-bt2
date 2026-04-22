package com.restaurant.bai2.service;



import com.restaurant.bai2.model.Dish;

import java.util.ArrayList;
import java.util.List;

public class DishService {

    public List<Dish> getAllDishes() {
        List<Dish> list = new ArrayList<>();

        list.add(new Dish(1L, "Phở bò", 500.00, true));
        list.add(new Dish(2L, "Bún chả", 45000.00, false));
        list.add(new Dish(3L, "Cơm tấm", 40000.00, true));

        return list;
    }
}
