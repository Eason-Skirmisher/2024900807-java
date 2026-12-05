package com.bubbletea;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;

@Entity
public class Drink {

    @Id
    private String id;
    private String name;
    @Enumerated(EnumType.STRING)
    private DrinkKind kind;
    @Column(name = "price_m_fen")
    private int priceMFen;

    protected Drink() { }

    public String getId() { return id; }

    public String getName() { return name; }

    public DrinkKind getKind() { return kind; }

    public int getPriceMFen() { return priceMFen; }
}