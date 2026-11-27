package com.bubbletea;

import java.util.Collection;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/drinks")
public class DrinkController {

    private final Map<String, Drink> menu = new TreeMap<>();

    public DrinkController() {
        menu.put("D01", new Drink("D01", "Classic Milk Tea", 1400));
        menu.put("D02", new Drink("D02", "Taro Milk Tea", 1700));
        menu.put("D03", new Drink("D03", "Mango Fruit Tea", 1800));
        menu.put("D04", new Drink("D04", "Lemon Green Tea", 1200));
        menu.put("D05", new Drink("D05", "Strawberry Smoothie", 2200));
    }

    @GetMapping
    public Collection<Drink> getDrinks() {
        return menu.values();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Drink> getDrink(@PathVariable String id) {
        Drink drink = menu.get(id);
        if (drink == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(drink);
    }
}