package com.restaurant.bai3.service;

import com.common.models.Dish;

import java.util.List;

public interface AdminDishService {
    public List<Dish> getAll();
    public Dish findById(Integer id);
}
