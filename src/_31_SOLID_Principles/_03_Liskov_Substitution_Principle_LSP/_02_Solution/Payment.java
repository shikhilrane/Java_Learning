package _31_SOLID_Principles._03_Liskov_Substitution_Principle_LSP._02_Solution;

// 2.

public interface Payment extends  NonRefundablePayment{
    void refund();
}
