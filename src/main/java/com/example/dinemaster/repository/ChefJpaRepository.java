package com.example.dinemaster.repository;

import java.util.ArrayList;
import com.example.dinemaster.model.Chef;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChefJpaRepository extends JpaRepository<Chef,Integer>{
    
}
