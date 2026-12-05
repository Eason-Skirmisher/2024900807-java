package com.bubbletea;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class DrinkService {

    private final DrinkRepository drinkRepository;

    public DrinkService(DrinkRepository drinkRepository) {
        this.drinkRepository = drinkRepository;
    }

    public List<DrinkResponse> findAll() {
        return drinkRepository.findAllByOrderByPriceMFenAsc().stream().map(DrinkResponse::from).toList();
    }

    public DrinkResponse findById(String id) {
        Drink drink = drinkRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("UNKNOWN_DRINK",
                        "Drink " + id + " does not exist"));
        return DrinkResponse.from(drink);
    }
}

