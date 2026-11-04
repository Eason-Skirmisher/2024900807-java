public class BankCard implements PaymentMethod {
    private double limit;
    public BankCard(double limit) {
        this.limit = limit;
    }

    @Override
    public boolean pay(double amount) {
        if(amount > limit) {
            return false;
        }
        System.out.println("Card: " + amount);
        return true;
    }
}