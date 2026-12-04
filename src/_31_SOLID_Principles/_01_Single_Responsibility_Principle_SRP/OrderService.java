package _31_SOLID_Principles._01_Single_Responsibility_Principle_SRP;

// 1

public class OrderService {
    public void createOrder(){
        System.out.println("Order Created");
    }

    public void cancelOrder(){
        System.out.println("Order Cancelled");
    }

//    public void processPayment(){
//        System.out.println("Payment processed");
//    }
//
//    public void sendEmail(){
//        System.out.println("Email Sent");
//    }
//
//    public void generateInvoice(){
//        System.out.println("Invoice generated");
//    }
}

// Every class should contain related method to it like create order or/and cancel order etc...
// But we should not create non-related methods in single class like createOrder which is related to order but should not have processPayment which is not related to order, instead it should have separate class