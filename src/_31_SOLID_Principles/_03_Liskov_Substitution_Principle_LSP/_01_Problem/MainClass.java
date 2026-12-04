package _31_SOLID_Principles._03_Liskov_Substitution_Principle_LSP._01_Problem;

import java.util.List;

public class MainClass {
    public static void main(String[] args) {
        PaymentClient client = new PaymentClient();

        List<Payment> paymentList = List.of(new Upi(), new CreditCard(), new Crypto());

        for (Payment payment : paymentList){
            client.processTransaction(payment);
        }
    }
}

/*
    Problem in the Code (Liskov Substitution Principle - LSP)
        1. The `Payment` interface contains two methods: `pay()` and `refund()`.
        2. `Upi` and `CreditCard` support both payment and refund operations, so they implement both methods successfully.
        3. However, `Crypto` supports payment but does not support refunds.
        4. To implement the `Payment` interface, `Crypto` is forced to override the `refund()` method, even though this operation is not supported.
        5. The `Crypto` class throws an `OperationNotSupportedException` when `refund()` is called.
        6. The `PaymentClient` calls both `pay()` and `refund()` for every payment type. Therefore, when a `Crypto` object is passed, the refund operation throws an exception.

    Why does this violate LSP?
        According to LSP, an object of a child class should be replaceable with an object of its parent type without changing the expected behavior of the program.
        Here, `Crypto` cannot properly replace `Payment` because calling `refund()` on it throws an exception.

    Conclusion: The `Payment` interface forces every payment type to implement a refund operation, even when some payment types do not support it. This violates the Liskov Substitution Principle.
*/