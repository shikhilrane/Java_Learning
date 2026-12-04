package _31_SOLID_Principles._02_Open_Closed_Principle_OCP;

// 1

public interface PaymentService {
    void processPayment();
}

// Below code is before implementing Open/Closed principle.
//public class PaymentService {
//    public void processPayment(String type){
//        if (type.equals("UPI")) {
//            System.out.println("Processing UPI payment");
//        } else if (type.equals("CC")) {
//            System.out.println("Processing Credit Card payment");
//        } else if (type.equals("NetBanking")) {
//            System.out.println("Processing Net Banking payment");
//        }
//    }
//}

// here, if we have to add a new payment type, we would have to modify the existing code, and at the time of adding new payment system like debit card, i may disturb the code of CC or NetBanking or any other code, so to avoid this we can use OCP principle and we can create a new class for each payment type and implement a common interface for all payment types, so that we can add new payment types without modifying the existing code.