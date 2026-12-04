package _31_SOLID_Principles._01_Single_Responsibility_Principle_SRP;

public class PaymentService {
    public void processPayment(){
        System.out.println("Payment processed");
    }

    public void processRefund(){
        System.out.println("Refund processed");
    }
}
