public class Main {
    public static void main(String[] args) {
        Product[] cart = {
            new Product("Mouse", 25.0),
            new DigitalProduct("E-book", 30.0),
            new HeavyProduct("Desk", 300.0, 20)
        };
        for (Product p : cart) {
            System.out.println(p);
        }
        System.out.println("Total: " + cartTotal(cart));
    }

    static double cartTotal(Product[] cart) {
        double sum = 0;
        for (Product p : cart) {
            sum = sum + p.total();
        }
        return sum;
    }
}