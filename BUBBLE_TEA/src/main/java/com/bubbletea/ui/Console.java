package com.bubbletea.ui;

import com.bubbletea.model.BrewingException;
import com.bubbletea.model.Cup;
import com.bubbletea.model.Customer;
import com.bubbletea.model.Drink;
import com.bubbletea.model.Ingredient;
import com.bubbletea.model.Order;
import com.bubbletea.model.Size;
import com.bubbletea.service.ShopService;
import java.util.List;
import java.util.Map;

public class Console {
    private final CommandReader reader = new CommandReader();
    private final ShopService shop = new ShopService();

    public void run() {
        String[] words = reader.nextCommand();
        while (words != null) {
            try {
                handle(words);
            } catch (BrewingException e) {
                System.out.println("ERROR " + e.getMessage());
            }
            words = reader.nextCommand();
        }
    }

    private void handle(String[] words) {
        String command = words[0];
        switch (command) {
            case "MENU" -> printMenu();
            case "ADD_CUSTOMER" -> addCustomer(words);
            case "NEW_ORDER" -> newOrder(words);
            case "ADD_CUP" -> addCup(words);
            case "SHOW_ORDER" -> showOrder(words);
            case "PAY" -> pay(words);
            case "CANCEL" -> cancel(words);
            case "STOCK" -> printStock();
            case "REPORT" -> printReport();
            default -> throw new BrewingException("UNKNOWN_COMMAND");
        }
    }

    private void printMenu() {
        for (Drink drink : shop.getMenu()) {
            System.out.println(drink.getId() + " " + drink.getName() + " "
                    + reader.money(drink.priceFen(Size.M)) + " "
                    + reader.money(drink.priceFen(Size.L)));
        }
    }

    private void addCustomer(String[] words) {
        Customer customer = shop.addCustomer(words[1], words[2], words[3]);
        System.out.println("OK customer " + customer.getId());
    }

    private void newOrder(String[] words) {
        Order order = shop.newOrder(words[1]);
        System.out.println("OK order " + order.getNumber());
    }

    private void addCup(String[] words) {
        int orderNumber = Integer.parseInt(words[1]);
        List<String> toppingWords = reader.toppingNames(words[5]);
        Cup cup = shop.addCup(orderNumber, words[2], words[3], words[4], toppingWords);
        System.out.println("OK cup " + reader.money(cup.priceFen()));
    }

    private void showOrder(String[] words) {
        Order order = shop.getOrder(Integer.parseInt(words[1]));
        System.out.println("ORDER " + order.getNumber() + " " + order.getCustomer().getId()
                + " " + order.getStatus() + " " + order.cupCount() + " "
                + reader.money(order.subtotalFen()));
    }

    private void pay(String[] words) {
        Order order = shop.pay(Integer.parseInt(words[1]));
        System.out.println("OK paid " + reader.money(order.getTotalFen())
                + " promo " + order.getPromotionName());
    }

    private void cancel(String[] words) {
        Order order = shop.cancel(Integer.parseInt(words[1]));
        System.out.println("OK cancelled " + order.getNumber());
    }

    private void printStock() {
        Map<Ingredient, Integer> stock = shop.getStock();
        for (Map.Entry<Ingredient, Integer> entry : stock.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }

    private void printReport() {
        System.out.println("REVENUE " + reader.money(shop.getRevenueFen()));
        System.out.println("ORDERS " + shop.getPaidOrderCount());
    }
}
