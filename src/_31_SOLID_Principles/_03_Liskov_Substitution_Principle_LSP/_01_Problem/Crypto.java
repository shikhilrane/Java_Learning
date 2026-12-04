package _31_SOLID_Principles._03_Liskov_Substitution_Principle_LSP._01_Problem;

import javax.naming.OperationNotSupportedException;

// 3.

public class Crypto implements Payment{
    @Override
    public void pay() {
        System.out.println("Crypto Payment Done!");
    }

    @Override
    public void refund() {
//        throw new OperationNotSupportedException("Refund not Supported");     // Commented because other programs are not running because of this
    }
}