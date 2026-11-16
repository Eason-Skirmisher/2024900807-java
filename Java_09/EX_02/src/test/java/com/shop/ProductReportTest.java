package com.shop;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductReportTest {
    private final List<Product> products = List.of(
            new Product("Mouse", 25.0),
            new Product("Pen", 1.5),
            new Product("Cable", 8.0),
            new Product("Lamp", 30.0),
            new Product("Notebook", 3.5));

    @Test
    void namesUnderTen() {
        assertEquals(List.of("Pen", "Cable", "Notebook"),
            ProductReport.namesUnder(products, 10));
    }

    @Test
    void countUnderTen() {
        assertEquals(3, ProductReport.countUnder(products, 10));
    }

    @Test
    void totalOfAllPrices() {
        assertEquals(68.0, ProductReport.totalPrice(products), 0.001);
    }

    @Test
    void findsThePen() {
        Optional<Product> foundPen = ProductReport.findByName(products, "Pen");
        assertTrue(foundPen.isPresent());
        assertEquals(1.5, foundPen.orElseThrow().price(), 0.001);
    }

    @Test
    void noPhoneInTheList() {
        Optional<Product> foundPhone = ProductReport.findByName(products, "Phone");
        assertTrue(foundPhone.isEmpty());
    }
}