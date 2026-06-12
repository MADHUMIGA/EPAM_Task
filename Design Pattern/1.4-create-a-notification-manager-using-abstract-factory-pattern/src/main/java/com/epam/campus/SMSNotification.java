package com.epam.campus;

/**
 * subclass for Notification type SMS
 */
public class SMSNotification extends Notification{
    public SMSNotification(String from, String to, String message) {
        super(from, to, message);
    }

    /**
     * sends SMS Notification
     */
    @Override
    public void sendNotification() {
        System.out.println("Sending SMS notification");
    }
}
