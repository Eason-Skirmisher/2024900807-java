package com.bubbletea;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello, Spring!";
    }

    @GetMapping("/drinks")
    public List<Drink> getDrinks() {
        return List.of(
                new Drink("D01", "Classic Milk Tea", 1400),
                new Drink("D02", "Taro Milk Tea", 1700),
                new Drink("D03", "Mango Fruit Tea", 1800),
                new Drink("D04", "Lemon Green Tea", 1200),
                new Drink("D05", "Strawberry Smoothie", 2200));
    }

    @GetMapping("/info")
    public ShopInfo getInfo() {
        return new ShopInfo("Bubble Tea Shop", "Xi'an", true);
    }
}