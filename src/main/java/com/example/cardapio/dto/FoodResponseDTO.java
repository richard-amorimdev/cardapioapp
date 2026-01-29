package com.example.cardapio.dto;

import com.example.cardapio.entities.Food;

public record FoodResponseDTO(Long id, String name, String description, int price) {
    public FoodResponseDTO(Food food) {
        this (food.getId(),
                food.getImage(),
                food.getTitle(),
                food.getPrice());
    }
}
