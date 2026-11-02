public class HeavyProduct extends Product {
    private double weight;

    public HeavyProduct(String name, double price, double weight) {
        super(name, price);
        this.weight = weight;
    }

    @Override
    public double deliveryCost() {
        return 5 + 2 * weight;
    }
}