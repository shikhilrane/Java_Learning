package _31_SOLID_Principles._04_Interface_Segregation_Principle_ISP.ISP_vs_LSP._02_Solution;

// 1.1

public class Upi implements Payment {
    @Override
    public void pay(Double amount) {
        System.out.println("UPI Payment Done!");
    }

    // Own method
    public void checkBalance(){
        System.out.println("Checking UPI Balance");
    }
}
