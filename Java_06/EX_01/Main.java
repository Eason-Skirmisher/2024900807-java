public class Main {
    public static void main(String[] args) {
        System.out.println(readQty("3"));
        System.out.println(readQty("abc"));
        System.out.println(readQty("-2"));
    }

    static int readQty(String input) {
        try {
            int qty = Integer.parseInt(input);
            if (qty < 0) {
                System.out.println("Invalid quantity: " + input);
                return 0;
            }
            return qty;
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity: " + input);
            return 0;
        }
    }
}