package com.restaurant.bai3.service;

import com.common.models.Dish;
import com.restaurant.bai2.repository.DishRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminDishServiceImpl implements AdminDishService {
    @Autowired
    private DishRepo dishRepo;

    @Override
    public List<Dish> getAll() {
        return dishRepo.getDishes();
    }

    @Override
    public Dish findById(Integer id) {
        return dishRepo.getDishes().stream()
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
