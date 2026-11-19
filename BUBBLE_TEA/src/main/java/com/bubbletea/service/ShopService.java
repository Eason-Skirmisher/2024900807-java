package com.bubbletea.service;

import com.bubbletea.model.BrewingException;
import com.bubbletea.model.Cup;
import com.bubbletea.model.Customer;
import com.bubbletea.model.CustomerType;
import com.bubbletea.model.Drink;
import com.bubbletea.model.FruitTea;
import com.bubbletea.model.Ice;
import com.bubbletea.model.Ingredient;
import com.bubbletea.model.Order;
import com.bubbletea.model.Size;
import com.bubbletea.model.Smoothie;
import com.bubbletea.model.Status;
import com.bubbletea.model.Topping;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShopService {
    private final Map<String, Customer> customers = new HashMap<>();
    private final Map<Integer, Order> orders = new HashMap<>();
    private final IngredientVault vault = new IngredientVault();
    private final List<Promotion> promotions = new ArrayList<>();
    private final List<Drink> menu = new ArrayList<>();
    private int nextOrderNumber = 1;

    public ShopService() {
        promotions.add(new StudentPromotion());
        promotions.add(new DuoPromotion());
        promotions.add(new BigOrderPromotion());
        menu.add(new Drink("D01", "Classic Milk Tea", 1400,
                Map.of(Ingredient.TEA, 200, Ingredient.MILK, 100)));
        menu.add(new Drink("D02", "Taro Milk Tea", 1700,
                Map.of(Ingredient.TEA, 150, Ingredient.MILK, 150, Ingredient.TARO, 40)));
        menu.add(new FruitTea("D03", "Mango Fruit Tea", 1800,
                Map.of(Ingredient.TEA, 200, Ingredient.MANGO, 80)));
        menu.add(new FruitTea("D04", "Lemon Green Tea", 1200,
                Map.of(Ingredient.TEA, 300, Ingredient.LEMON, 20)));
        menu.add(new Smoothie("D05", "Strawberry Smoothie", 2200,
                Map.of(Ingredient.MILK, 100, Ingredient.STRAWBERRY, 120)));
    }

    public Customer addCustomer(String id, String name, String typeWord) {
        if (customers.containsKey(id)) {
            throw new BrewingException("DUPLICATE_CUSTOMER");
        }
        CustomerType type;
        try {
            type = CustomerType.valueOf(typeWord);
        } catch (IllegalArgumentException e) {
            throw new BrewingException("INVALID_OPTION");
        }
        Customer customer = new Customer(id, name, type);
        customers.put(id, customer);
        return customer;
    }

    public Order newOrder(String customerId) {
        Customer customer = customers.get(customerId);
        if (customer == null) {
            throw new BrewingException("UNKNOWN_CUSTOMER");
        }
        Order order = new Order(nextOrderNumber, customer);
        orders.put(nextOrderNumber, order);
        nextOrderNumber = nextOrderNumber + 1;
        return order;
    }

    public Order getOrder(int number) {
        Order order = orders.get(number);
        if (order == null) {
            throw new BrewingException("UNKNOWN_ORDER");
        }
        return order;
    }

    public Cup addCup(int orderNumber, String drinkId, String sizeWord, String iceWord,
            List<String> toppingWords) {
        Order order = getOrder(orderNumber);
        Drink drink = findDrink(drinkId);
        Size size;
        Ice ice;
        try {
            size = Size.valueOf(sizeWord);
        } catch (IllegalArgumentException e) {
            throw new BrewingException("INVALID_OPTION");
        }
        try {
            ice = Ice.valueOf(iceWord);
        } catch (IllegalArgumentException e) {
            throw new BrewingException("INVALID_OPTION");
        }
        List<Topping> toppings = new ArrayList<>();
        for (String word : toppingWords) {
            try {
                toppings.add(Topping.valueOf(word));
            } catch (IllegalArgumentException e) {
                throw new BrewingException("INVALID_OPTION");
            }
        }
        Cup cup = new Cup(drink, size, ice, toppings);
        order.addCup(cup);
        return cup;
    }

    public Order pay(int number) {
        Order order = getOrder(number);
        if (order.getStatus() != Status.NEW) {
            throw new BrewingException("INVALID_STATE");
        }
        if (order.cupCount() == 0) {
            throw new BrewingException("EMPTY_ORDER");
        }
        Map<Ingredient, Integer> needed = new HashMap<>();
        for (Cup cup : order.getCups()) {
            Map<Ingredient, Integer> recipe = cup.drink().recipeFor(cup.size());
            for (Map.Entry<Ingredient, Integer> entry : recipe.entrySet()) {
                int quantity = needed.getOrDefault(entry.getKey(), 0);
                needed.put(entry.getKey(), quantity + entry.getValue());
            }
        }
        vault.drainFor(needed);
        Promotion best = null;
        int bestDiscount = 0;
        for (Promotion promotion : promotions) {
            if (!promotion.appliesTo(order)) {
                continue;
            }
            int discount = promotion.discountFen(order);
            if (discount > bestDiscount) {
                best = promotion;
                bestDiscount = discount;
            }
        }
        String promotionName = "NONE";
        if (best != null) {
            promotionName = best.getName();
        }
        order.pay(order.subtotalFen() - bestDiscount, promotionName);
        return order;
    }

    public Order cancel(int number) {
        Order order = getOrder(number);
        order.cancel();
        return order;
    }

    public List<Drink> getMenu() {
        List<Drink> sorted = new ArrayList<>(menu);
        sorted.sort(Comparator
                .comparing((Drink drink) -> drink.priceFen(Size.M))
                .thenComparing(Drink::getId));
        return sorted;
    }

    public Map<Ingredient, Integer> getStock() {
        return vault.snapshot();
    }

    public int getRevenueFen() {
        int sum = 0;
        for (Order order : orders.values()) {
            if (order.getStatus() == Status.PAID) {
                sum = sum + order.getTotalFen();
            }
        }
        return sum;
    }

    public int getPaidOrderCount() {
        int count = 0;
        for (Order order : orders.values()) {
            if (order.getStatus() == Status.PAID) {
                count = count + 1;
            }
        }
        return count;
    }

    private Drink findDrink(String id) {
        for (Drink drink : menu) {
            if (drink.getId().equals(id)) {
                return drink;
            }
        }
        throw new BrewingException("UNKNOWN_DRINK");
    }
}
