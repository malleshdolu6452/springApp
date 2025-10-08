package com.example.dinemaster.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import com.example.dinemaster.model.Restaurant;
import com.example.dinemaster.service.RestaurantJpaService;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController{

    @Autowired
    private RestaurantJpaService restaurantJpaServ;

    @GetMapping("")
    public ArrayList<Restaurant> getAllRestaurants(){
        return restaurantJpaServ.getAllRestaurants();
    }

    @GetMapping("/{id}")
    public Restaurant getRestaurantById(@PathVariable int id){
        return restaurantJpaServ.getRestaurantById(id);
    }

    @PostMapping("")
    public Restaurant addRestaurant(@RequestBody Restaurant record){
        return restaurantJpaServ.addRestaurant(record);
    }

    @PutMapping("/{id}")
    public Restaurant updateRestaurant(@PathVariable int id,@RequestBody Restaurant record){
        return restaurantJpaServ.updateRestaurant(id,record);
    }

    @DeleteMapping("/{id}")
    public void deleteRestaurant(@PathVariable int id){
        restaurantJpaServ.deleteRestaurant(id);
    }
}

