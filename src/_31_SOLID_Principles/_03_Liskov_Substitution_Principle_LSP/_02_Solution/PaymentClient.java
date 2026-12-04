package _31_SOLID_Principles._03_Liskov_Substitution_Principle_LSP._02_Solution;

// 3

public class PaymentClient {
    public void processTransaction(Payment payment) {
        payment.pay();
        payment.refund();
    }

    public void processTransaction(NonRefundablePayment payment) {
        payment.pay();
    }
}
