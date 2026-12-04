package _31_SOLID_Principles._04_Interface_Segregation_Principle_ISP.ISP_vs_LSP._01_Problem;

// 1.2

import javax.naming.OperationNotSupportedException;

public class CreditCard implements Payment {
    @Override
    public void pay(Double amount) throws OperationNotSupportedException {
        if (amount > 10000) {
            throw new OperationNotSupportedException("Amount Exceeded");
        }
        System.out.println("Credit Card Payment Done!");
    }
}
