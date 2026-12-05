package com.bubbletea;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ToppingService {

    private final ToppingRepository toppingRepository;

    public ToppingService(ToppingRepository toppingRepository) {
        this.toppingRepository = toppingRepository;
    }

    public List<ToppingResponse> findAll() {
        return toppingRepository.findAll().stream().map(ToppingResponse::from).toList();
    }
}
