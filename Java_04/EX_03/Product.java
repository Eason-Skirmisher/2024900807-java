public class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double deliveryCost() {
        return 5.0;
    }

    public double total() {
        return price + deliveryCost();
    }

    @Override
    public String toString() {
        return name + ": " + total() + " CNY";
    }
}