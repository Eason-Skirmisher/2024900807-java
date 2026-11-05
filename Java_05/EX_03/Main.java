import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Customer> visits = new ArrayList<>();
        visits.add(new Customer("Zhang Min", "zhang.min@mail.com"));
        visits.add(new Customer("Li Wei", "li.wei@mail.com"));
        visits.add(new Customer("Li Wei", "li.wei@mail.com"));
        System.out.println("Customers: " + countUnique(visits));

        Map<String, PaymentMethod> methods = new HashMap<>();
        methods.put("wechat", new WeChatPay());
        methods.put("card", new BankCard(50));
        checkout(methods, "wechat", 30);
        checkout(methods, "card", 75);
        checkout(methods, "cash", 10);
    }

    static int countUnique(List<Customer> visits) {
        return new HashSet<>(visits).size();
    }

    static void checkout(Map<String, PaymentMethod> methods, String name, double total) {
        PaymentMethod method = methods.get(name);
        if (method == null) {
            System.out.println("Unknown payment method: " + name);
            return;
        }
        if (method.pay(total)) {
            System.out.println("Order paid");
        } else {
            System.out.println("Payment refused");
        }
    }
}