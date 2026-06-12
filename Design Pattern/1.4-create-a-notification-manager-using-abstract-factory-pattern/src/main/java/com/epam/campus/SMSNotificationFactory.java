package com.epam.campus;

public class SMSNotificationFactory implements NotificationFactory{

    /**
     * sms factory method
     * @param type sms type
     * @param from sender
     * @param to receiver
     * @param message context
     * @return sms object if type mates else throws exception
     */
    public Notification createNotification(String type,String from, String to, String message){
        return switch (type.toLowerCase()) {
            case "sms" -> new SMSNotification(from, to, message);
            default -> throw new IllegalArgumentException("Unknown sms type");
        };
    }
}
