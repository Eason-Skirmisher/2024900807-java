public class Main {
    public static void main(String[] args) {
        Product cable = new Product("USB cable", 4.5);
        System.out.println(cable);
        cable.setPrice(-3);
        cable.setPrice(3.9);
        System.out.println(cable.getName() + ": " + cable.getPrice());
    }
}