package com.example.cardapio.dto;

import com.example.cardapio.entities.Food;

public record FoodRequestDTO(String Title, String Image, Integer Price) {
    public FoodRequestDTO(Food food) {
        this (food.getTitle(),
                food.getImage(),
                food.getPrice());
    }
}
