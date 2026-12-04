package _31_SOLID_Principles._03_Liskov_Substitution_Principle_LSP._02_Solution;

// 2.2

public class CreditCard implements Payment {
    @Override
    public void pay() {
        System.out.println("Credit Card Payment Done!");
    }

    @Override
    public void refund() {
        System.out.println("Credit Card Refund Done!");
    }
}
