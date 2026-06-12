package com.epam.campus;


public class EmailNotificationFactory implements NotificationFactory{

    /**
     * email factory method
     * @param type email type
     * @param from sender
     * @param to receiver
     * @param message context
     * @return email object if type mates else throws exception
     */
    public Notification createNotification(String type,String from, String to, String message){
        return switch (type.toLowerCase()) {
            case "email" -> new EmailNotification(from, to, message);
            case "gmail" -> throw new IllegalArgumentException("UnSupported email type");
            default -> throw new IllegalArgumentException("Unknown email type");
        };
    }
}
