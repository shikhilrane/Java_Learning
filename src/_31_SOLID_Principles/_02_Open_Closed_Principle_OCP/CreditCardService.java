package _31_SOLID_Principles._02_Open_Closed_Principle_OCP;

public class CreditCardService implements PaymentService{
    @Override
    public void processPayment() {
        System.out.println("Processing Credit Card Payment");
    }
}
