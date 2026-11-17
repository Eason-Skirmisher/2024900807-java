package com.bubbletea.model;

public class BrewingException extends RuntimeException {

    public BrewingException(String code) {
        super(code);
    }
}
