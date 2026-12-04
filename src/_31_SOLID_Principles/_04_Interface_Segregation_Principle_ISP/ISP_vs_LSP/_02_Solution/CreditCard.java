package _31_SOLID_Principles._04_Interface_Segregation_Principle_ISP.ISP_vs_LSP._02_Solution;

// 1.2

import javax.naming.OperationNotSupportedException;

public class CreditCard implements Payment {
    @Override
    public void pay(Double amount) throws OperationNotSupportedException {
        if (amount > 10000) {
            System.out.println("Payment limit not supported");
            return;
        }
        System.out.println("Credit Card Payment Done!");
    }
}
