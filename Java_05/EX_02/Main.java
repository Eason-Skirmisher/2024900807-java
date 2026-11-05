public class Main {
    public static void main(String[] args) {
        Stock stock = new Stock();
        stock.add("Mouse", 12);
        stock.add("USB cable", 40);
        stock.add("Mouse", 3);
        System.out.println(stock.remove("Mouse", 5));
        System.out.println(stock.remove("Pen", 1));
        System.out.println(stock.quantity("Pen"));
        stock.printReport();
    }
}