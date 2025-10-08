package com.example.dinemaster.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;
import java.util.List;
import com.example.dinemaster.model.Restaurant;
import com.example.dinemaster.repository.RestaurantJpaRepository;
import com.example.dinemaster.repository.RestaurantRepository;

@Service
public class RestaurantJpaService implements RestaurantRepository{

    @Autowired
    private RestaurantJpaRepository restaurantJpaRepo;

    @Override
    public ArrayList<Restaurant> getAllRestaurants(){
        ArrayList<Restaurant> arr=new ArrayList<>(restaurantJpaRepo.findAll());
        return arr;
    }

    @Override
    public Restaurant getRestaurantById(int id){
        try{
            Restaurant record=restaurantJpaRepo.findById(id).get();
            return record;
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
    
    @Override
    public Restaurant addRestaurant(Restaurant record){
        restaurantJpaRepo.save(record);
        return record;
    }

    @Override
    public Restaurant updateRestaurant(int id,Restaurant record){
        Restaurant exRecord= getRestaurantById(id);
        if(record.getName()!=null){
            exRecord.setName(record.getName());
        }
        if(record.getAddress()!=null){
            exRecord.setAddress(record.getAddress());
        }
        if(record.getCuisineType()!=null){
            exRecord.setCuisineType(record.getCuisineType());
        }
        if(record.getRating()!=0){
            exRecord.setRating(record.getRating());
        }
        restaurantJpaRepo.save(exRecord);
        return exRecord;
    }

    @Override
    public void deleteRestaurant(int id){
        getRestaurantById(id);
        restaurantJpaRepo.deleteById(id);
        throw new ResponseStatusException(HttpStatus.NO_CONTENT);
    }
}