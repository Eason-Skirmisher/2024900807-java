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

    public List<Drink> findAll() {
        return drinkRepository.findAll();
    }

    public Optional<Drink> findById(String id) {
        return drinkRepository.findById(id);
    }
}