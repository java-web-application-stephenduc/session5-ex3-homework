package com.restaurant.bai2.repository;

import com.common.models.Dish;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DishRepo {
    private final List <Dish> dishes = new ArrayList<>();

    public DishRepo() {
        dishes.add(new Dish(1, "Phở Bò Tái Lăn", 55000.0, true));
        dishes.add(new Dish(2, "Bún Chả Hà Nội", 45000.0, false));
        dishes.add(new Dish(3, "Cơm Tấm Sườn Bì", 40000.0, true));
        dishes.add(new Dish(4, "Bánh Mì Hội An", 25000.0, false));
    }

    public List<Dish> getDishes() {
        return dishes;
    }
}
