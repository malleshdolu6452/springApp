package com.example.dinemaster.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;
import java.util.List;
import com.example.dinemaster.model.Chef;
import com.example.dinemaster.repository.ChefJpaRepository;
import com.example.dinemaster.repository.ChefRepository;
import com.example.dinemaster.model.Restaurant;
import com.example.dinemaster.repository.RestaurantJpaRepository;

@Service
public class ChefJpaService implements ChefRepository{

   @Autowired
   private ChefJpaRepository chefJpaRepo;
   @Autowired
   private RestaurantJpaRepository rJpaRepo;

   @Override
   public ArrayList<Chef> getAllChefs(){
      ArrayList<Chef> arr=new ArrayList<>(chefJpaRepo.findAll());
      return arr;
   }

   @Override
   public Chef getChefById(int id){
      try{
         Chef record=chefJpaRepo.findById(id).get();
         return record;
      }
      catch(Exception e){
         throw new ResponseStatusException(HttpStatus.NOT_FOUND);
      }
   }

   @Override
   public Chef addChef(Chef record){
      Restaurant r=record.getRestaurant();
      int rid=r.getId();
      try{
         Restaurant r2=rJpaRepo.findById(rid).get();
         record.setRestaurant(r2);
      }
      catch(Exception e){
         throw new ResponseStatusException(HttpStatus.NOT_FOUND);
      }
      chefJpaRepo.save(record);
      return record;
   }

   @Override
   public Chef updateChef(int id,Chef record){
      Chef exRecord =getChefById(id);
      if(record.getRestaurant()!=null){
         int rid=record.getRestaurant().getId();
         try{
            Restaurant rec=rJpaRepo.findById(rid).get();
            exRecord.setRestaurant(rec);
         }catch(Exception e){throw new ResponseStatusException(HttpStatus.NOT_FOUND);}
      }
      if(record.getFirstName()!=null){
         exRecord.setFirstName(record.getFirstName());
      }
      if(record.getLastName()!=null){
         exRecord.setLastName(record.getLastName());
      }
      if(record.getExpertise()!=null){
         exRecord.setExpertise(record.getExpertise());
      }
      if(record.getExperienceYears()!=0){
         exRecord.setExperienceYears(record.getExperienceYears());
      }
      chefJpaRepo.save(exRecord);
      return exRecord;
   }

   @Override
   public void deleteChef(int id){
      getChefById(id);
      chefJpaRepo.deleteById(id);
      throw new ResponseStatusException(HttpStatus.NO_CONTENT);
   }

   @Override
   public Restaurant getChefsRestaurant(int id){
      Chef record=getChefById(id);
      return record.getRestaurant();
   }
}