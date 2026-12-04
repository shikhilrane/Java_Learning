package _31_SOLID_Principles._03_Liskov_Substitution_Principle_LSP._02_Solution;

// 2.1

public class Upi implements Payment {
    @Override
    public void pay() {
        System.out.println("UPI Payment Done!");
    }

    @Override
    public void refund() {
        System.out.println("UPI Refund Done!");
    }

    // Own method
    public void checkBalance(){
        System.out.println("Checking UPI Balance");
    }
}
