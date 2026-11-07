public class Product {
    private String name;
    private int stock;

    public Product(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }

    public int getStock() {
        return stock;
    }

    public void remove(int qty) throws OutOfStockException {
        if (qty > stock) {
            throw new OutOfStockException("Only " + stock + " left");
        }
        stock = stock - qty;
    }
}