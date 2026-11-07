public class Main {
    public static void main(String[] args) {
        PaymentMethod wallet = new Wallet(100);
        checkout(wallet, 30);
        checkout(wallet, 500);
        checkout(wallet, -5);
    }

    static void checkout(PaymentMethod method, double amount) {
        try {
            method.pay(amount);
            System.out.println("Paid: " + amount);
        } catch (PaymentFailedException e) {
            System.out.println("Payment failed: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Receipt closed");
        }
    }
}