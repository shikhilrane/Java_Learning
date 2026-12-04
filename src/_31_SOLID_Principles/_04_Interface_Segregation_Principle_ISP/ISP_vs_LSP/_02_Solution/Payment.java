package _31_SOLID_Principles._04_Interface_Segregation_Principle_ISP.ISP_vs_LSP._02_Solution;

// 1.

import javax.naming.OperationNotSupportedException;

public interface Payment {
    void pay(Double amount) throws OperationNotSupportedException;
}

/*
    LSP vs ISP – Payment Example (Changed in Credit Card)

        Problem:
            1. The `Payment` interface contains a `pay()` method implemented by both `Upi` and `CreditCard`.
            2. The `CreditCard` class has a business restriction that it cannot process payments above ₹10,000.
            3. The `Upi` class does not have this restriction.
            4. The `PaymentClient` accepts any implementation of the `Payment` interface and calls its `pay()` method.
            5. If the client passes a `CreditCard` object with an amount greater than ₹100,000, the payment is rejected.

        Does this violate LSP?
            It depends on the contract defined by the `Payment` interface.
            - If the `Payment` contract promises to process all payment amounts, then `CreditCard` violates LSP by introducing an additional restriction.
            - If the contract clearly defines that Credit Card payments are limited to ₹100,000, then rejecting higher amounts is expected behavior and does not violate LSP.

        Solution:
            1. We should define the expected payment behavior clearly in the `Payment` contract.
            2. The `CreditCard` class can retain its ₹100,000 payment limit because it is a valid business requirement.
            3. The `CreditCard` class should reject payments above the limit gracefully.
            4. The `PaymentClient` should handle payment rejection according to the defined contract.
            5. All payment implementations must follow the behavioral contract defined by the interface.

        Conclusion:LSP does not mean that every implementation must behave identically. It means every implementation must respect the behavioral contract defined by its parent interface.

        Important: An exception or payment rejection does not automatically violate LSP. It violates LSP only when the implementation breaks the expected contract.
*/