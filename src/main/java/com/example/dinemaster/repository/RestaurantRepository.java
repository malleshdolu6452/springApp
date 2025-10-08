package com.example.dinemaster.repository;

import com.example.dinemaster.model.Restaurant;
import java.util.ArrayList;
public interface RestaurantRepository{
    ArrayList<Restaurant> getAllRestaurants();
    void deleteRestaurant(int id);
    Restaurant updateRestaurant(int id,Restaurant record);
    Restaurant addRestaurant(Restaurant record);
    Restaurant getRestaurantById(int id);
}