package com.bubbletea;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello, Spring!";
    }

    @GetMapping("/info")
    public ShopInfo getInfo() {
        return new ShopInfo("Bubble Tea Shop", "Xi'an", true);
    }
}