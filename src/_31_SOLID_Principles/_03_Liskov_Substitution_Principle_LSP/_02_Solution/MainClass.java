package _31_SOLID_Principles._03_Liskov_Substitution_Principle_LSP._02_Solution;

import java.util.List;

public class MainClass {
    public static void main(String[] args) {
        PaymentClient client = new PaymentClient();

        List<Payment> paymentList = List.of(new Upi(), new CreditCard());

        for (Payment payment : paymentList){
            client.processTransaction(payment);
        }


        NonRefundablePayment nonRefundablePayment = new Crypto();
        client.processTransaction(nonRefundablePayment);
    }
}

/*
    Solution (Liskov Substitution Principle - LSP)
        1. We created a separate `NonRefundablePayment` interface containing only the `pay()` method.
        2. The `Payment` interface extends `NonRefundablePayment` and adds the `refund()` method.
        3. `Upi` and `CreditCard` implement the `Payment` interface because they support both payment and refund operations.
        4. `Crypto` implements only the `NonRefundablePayment` interface because it supports payment but does not support refunds.
        5. The `PaymentClient` has two overloaded `processTransaction()` methods:
           - One accepts `Payment` and performs both payment and refund operations.
           - Another accepts `NonRefundablePayment` and performs only the payment operation.
        6. Now, `Crypto` can be passed to the `PaymentClient` without throwing an unsupported operation exception.

    Conclusion: By separating refundable and non-refundable payment interfaces, each payment type implements only the operations it supports. This allows objects to be used according to their expected behavior and follows the Liskov Substitution Principle.
*/