package _31_SOLID_Principles._04_Interface_Segregation_Principle_ISP.ISP_vs_LSP._01_Problem;

// 1.

import javax.naming.OperationNotSupportedException;

public interface Payment {
    void pay(Double amount) throws OperationNotSupportedException;
}

/*
    Problem in the Code (LSP vs ISP)
        1. The `Payment` interface contains a `pay()` method that is implemented by both `Upi` and `CreditCard`.
        2. The `CreditCard` class has an additional restriction: it does not allow payments above ₹10,000 and throws an `OperationNotSupportedException` if the amount exceeds this limit.
        3. However, the `Upi` class does not have this restriction and can process the payment without throwing this exception.
        4. The `PaymentClient` accepts any object implementing the `Payment` interface and calls its `pay()` method.
        5. If the client passes a `CreditCard` object with an amount greater than ₹10,000, the payment fails with an exception, even though the client expects the payment operation to be processed.

    Why does this violate LSP?
        According to LSP, an implementation should be replaceable with another implementation of the same interface without breaking the expected behavior of the client.
        Here, `CreditCard` introduces an additional restriction that is not defined in the `Payment` interface. Therefore, substituting `CreditCard` for another `Payment` implementation can cause unexpected behavior.

    Conclusion: The `CreditCard` implementation adds a stricter precondition (maximum payment amount) than the general `Payment` contract. This violates the Liskov Substitution Principle.

    Note: This is an LSP violation, not an ISP violation, because the problem is related to substitutability and behavioral expectations, not unnecessary interface methods.
*/