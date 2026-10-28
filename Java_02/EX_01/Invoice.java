public class Invoice {

    public static void main(String[] args) {
        System.out.printf("%.2f%n", withVat(100.0));
        System.out.printf("%.2f%n", discountRate(1200.0));
        System.out.printf("%.2f%n", discountRate(600.0));
        System.out.printf("%.2f%n", discountRate(80.0));
        System.out.printf("%.2f%n", finalPrice(1200.0));
    }

    static double withVat(double price) {
        return price * 1.13;
    }

    static double discountRate(double total) {
        if (total > 1000) {
            return 0.10;
        } else if (total >500) {
            return 0.05;
        } else {
            return 0.0;
        }
    }

    static double finalPrice(double total) {
        double afterdiscount = total * (1 - discountRate(total));
        return withVat(afterdiscount);
    }
}