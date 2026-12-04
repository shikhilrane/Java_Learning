package _31_SOLID_Principles._01_Single_Responsibility_Principle_SRP;

public class NotificationService {
    public void sendEmail(){
        System.out.println("Email Sent");
    }

    public void sendSms(){
        System.out.println("SMS Sent");
    }
}
