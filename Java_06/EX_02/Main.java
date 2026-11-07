public class Main {
    public static void main(String[] args) {
        Product mouse = new Product("Mouse", 12);
        try {
            mouse.remove(5);
            mouse.remove(20);
            System.out.println("Never printed");
        } catch (OutOfStockException e) {
            System.out.println("Sorry: " + e.getMessage());
        }
        System.out.println("Stock: " + mouse.getStock());
    }
}