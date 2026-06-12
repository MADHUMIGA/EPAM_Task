package com.epam.campus;


public class Main {
    public static void main(String[] args) {
        Notification email=new EmailNotification("@Madhu","@Pranav","Are you free?");
        Notification sms=new SMSNotification("@Madhu","@Pavi","Whats-up!");
        Notification push=new PushNotification("@Madhu","@Malu","Happy Birthday!!");

        email.sendNotification();
        System.out.println("From: "+email.getFrom()+" To: "+ email.getTo()+" Message: "+ email.getMessage());
        email.sentTimestamp();
        sms.sendNotification();
        System.out.println("From: "+sms.getFrom()+" To: "+ sms.getTo()+" Message: "+ sms.getMessage());
        sms.sentTimestamp();
        push.sendNotification();
        System.out.println("From: "+push.getFrom()+" To: "+ push.getTo()+" Message: "+ push.getMessage());
        push.sentTimestamp();
    }
}
