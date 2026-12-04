package _31_SOLID_Principles._01_Single_Responsibility_Principle_SRP;

public class BillingService {
    public void generateInvoice(){
        System.out.println("Invoice generated");
    }

    public void downloadInvoice(){
        System.out.println("Invoice downloaded");
    }
}
