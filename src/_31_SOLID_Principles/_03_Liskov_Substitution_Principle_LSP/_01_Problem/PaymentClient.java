package _31_SOLID_Principles._03_Liskov_Substitution_Principle_LSP._01_Problem;

// 2

public class PaymentClient {
    public void processTransaction(Payment payment) {
        payment.pay();
        payment.refund();
    }
}
