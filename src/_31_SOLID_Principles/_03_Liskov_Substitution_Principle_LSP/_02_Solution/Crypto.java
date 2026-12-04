package _31_SOLID_Principles._03_Liskov_Substitution_Principle_LSP._02_Solution;

// 1.1

public class Crypto implements NonRefundablePayment {
    @Override
    public void pay() {
        System.out.println("Crypto Payment Done!");
    }
}