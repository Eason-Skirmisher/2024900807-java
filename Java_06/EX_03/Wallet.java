public class Wallet implements PaymentMethod {
    private double balance;

    public Wallet(double balance) {
        this.balance = balance;
    }

    @Override
    public void pay(double amount) throws PaymentFailedException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount: " + amount);
        }
        if (amount > balance) {
            throw new PaymentFailedException("Not enough money (" + balance + " left)");
        }
        balance = balance - amount;
    }
}