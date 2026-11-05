import java.util.*;

public class Stock {
    private Map<String, Integer> items = new TreeMap<>();

    public void add(String product, int qty) {
        items.put(product, items.getOrDefault(product, 0) + qty);
    }

    public int quantity(String product) {
        return items.getOrDefault(product, 0);
    }

    public boolean remove(String product, int qty) {
        if (qty <= 0) {
            return false;
        }
        if (items.getOrDefault(product, 0) < qty) {
            return false;
        }
        items.put(product, items.getOrDefault(product, 0) - qty);
        return true;
    }

    public void printReport() {
        for (String p : items.keySet()) {
            System.out.println(p + ": " + items.get(p));
        }
    }
}