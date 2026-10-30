public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner) {
        this.owner = owner;
        this.balance = 0;
    }

    public void deposit(double amount) {
        if(amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }
        balance = balance + amount; 
    }

    public boolean withdraw(double amount) {
        if(amount <= 0) {
            return false;
        }
        if (balance < amount) {
            return false;
        }
        balance = balance - amount;
        return true;
    }

    public double getBalance() {
        return balance;
    }

    @Override 
    public String toString() {
        return owner + ": " + balance + " CNY";
    }
}
