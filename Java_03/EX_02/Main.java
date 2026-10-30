public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Li Wei");
        account.deposit(100);
        account.deposit(-20);
        System.out.println(account.withdraw(30));
        System.out.println(account.withdraw(500));
        System.out.println(account);
    }
}