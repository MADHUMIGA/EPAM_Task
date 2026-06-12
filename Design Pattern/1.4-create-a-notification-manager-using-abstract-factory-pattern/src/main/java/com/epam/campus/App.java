package com.epam.campus;

/**
 * Creates a Notification Manager using Abstract Factory Pattern
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Notification System !");

        NotificationFactory emailFactory= new EmailNotificationFactory();
        NotificationFactory smsFactory =new SMSNotificationFactory();

        Notification email=null;
        Notification sms=null;

        try {
           email = emailFactory.createNotification("email", "@Madhu", "@Pranav", "Are you free?");
           sms = smsFactory.createNotification("sms", "@Madhu", "@Pavi", "Whats-up!");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            return;
        }

        email.sendNotification();
        System.out.println("From: "+email.getFrom()+" To: "+ email.getTo()+" Message: "+ email.getMessage());
        email.sentTimestamp();
        sms.sendNotification();
        System.out.println("From: "+sms.getFrom()+" To: "+ sms.getTo()+" Message: "+ sms.getMessage());
        sms.sentTimestamp();



    }
}
