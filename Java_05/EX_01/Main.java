public class Main {
    public static void main(String[] args) {
        checkout(new WeChatPay(), 75.0);
        checkout(new BankCard(5000), 75.0);
        checkout(new BankCard(50), 75.0);
    }

    static void checkout(PaymentMethod method, double total) {
        if (method.pay(total)) {
            System.out.println("Order paid");
        } else {
            System.out.println("Payment refused");
        }
    }
}