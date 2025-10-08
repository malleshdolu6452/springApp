package com.example.dinemaster.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import com.example.dinemaster.model.Chef;
import com.example.dinemaster.service.ChefJpaService;
import com.example.dinemaster.model.Restaurant;

@RestController
@RequestMapping("")
public class ChefController{

    @Autowired
    private ChefJpaService chefJpaServ;

    @GetMapping("/restaurants/chefs")
    public ArrayList<Chef> getAllChefs(){
        return chefJpaServ.getAllChefs();
    }

    @GetMapping("/restaurants/chefs/{id}")
    public Chef getChefById(@PathVariable int id){
        return chefJpaServ.getChefById(id);
    }
    
    @PostMapping("/restaurants/chefs")
    public Chef addChef(@RequestBody Chef record){
        return chefJpaServ.addChef(record);
    }

    @PutMapping("/restaurants/chefs/{id}")
    public Chef updateChef(@PathVariable int id,@RequestBody Chef record){
        return chefJpaServ.updateChef(id,record);
    }
    @DeleteMapping("/restaurants/chefs/{id}")
    public void deleteChef(@PathVariable int id){
        chefJpaServ.deleteChef(id);
    }
    @GetMapping("/chefs/{id}/restaurant")
    public Restaurant getChefsRestaurant(@PathVariable int id){
        return chefJpaServ.getChefsRestaurant(id);
    }
}
