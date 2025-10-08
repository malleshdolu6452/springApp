package com.example.dinemaster.repository;

import java.util.ArrayList;
import com.example.dinemaster.model.Chef;
import com.example.dinemaster.model.Restaurant;

public interface ChefRepository{
    ArrayList<Chef> getAllChefs();
    void deleteChef(int id);
    Chef updateChef(int id,Chef record);
    Chef addChef(Chef record);
    Chef getChefById(int id);
    Restaurant getChefsRestaurant(int id);
}
