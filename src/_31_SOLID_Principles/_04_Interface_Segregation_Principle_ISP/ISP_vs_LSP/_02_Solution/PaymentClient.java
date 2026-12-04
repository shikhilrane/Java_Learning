package _31_SOLID_Principles._04_Interface_Segregation_Principle_ISP.ISP_vs_LSP._02_Solution;

// 2

import javax.naming.OperationNotSupportedException;

public class PaymentClient {
    public void processTransaction(Payment payment) throws OperationNotSupportedException {
        payment.pay(100.0);
    }
}
