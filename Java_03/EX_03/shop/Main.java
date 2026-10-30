package shop;

import shop.model.Customer;

public class Main {
    public static void main(String[] args) {
        Customer a = new Customer("Li Wei", "li.wei@mail.com");
        Customer b = new Customer("Wei Li", "li.wei@mail.com");
        Customer c = new Customer("Zhang Min", "zhang.min@mail.com");
        System.out.println(a);
        System.out.println(a == b);
        System.out.println(a.equals(b));
        System.out.println(a.equals(c));
    }
}