package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.modelo.Ingredient;

@Repository
public interface IngredientDao extends JpaRepository<Ingredient,Long> {
    
}
