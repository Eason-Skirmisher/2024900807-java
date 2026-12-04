package com.bubbletea;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class DrinkService {

    private final DrinkRepository drinkRepository;

    public DrinkService(DrinkRepository drinkRepository) {
        this.drinkRepository = drinkRepository;
    }

    public List<DrinkResponse> findAll() {
        return drinkRepository.findAll().stream().map(DrinkResponse::from).toList();
    }

    public Optional<DrinkResponse> findById(String id) {
        return drinkRepository.findById(id).map(DrinkResponse::from);
    }
}