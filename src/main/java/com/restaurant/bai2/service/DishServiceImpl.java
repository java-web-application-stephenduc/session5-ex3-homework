package com.restaurant.bai2.service;
import com.common.models.Dish;
import com.restaurant.bai2.repository.DishRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DishServiceImpl implements DishService {

    @Autowired
    private DishRepo dishRepo;

    @Override
    public List<Dish> getDishes() {
        return dishRepo.getDishes();
    }
}