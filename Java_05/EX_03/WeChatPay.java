public class WeChatPay implements PaymentMethod {
    @Override
    public boolean pay (double amount) {
        System.out.println("WeChat Pay: " + amount);
        return true;
    }
}