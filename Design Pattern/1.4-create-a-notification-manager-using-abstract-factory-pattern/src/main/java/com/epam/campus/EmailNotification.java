package com.epam.campus;

/**
 * subclass for Notification type email
 */
public class EmailNotification extends Notification{

    public EmailNotification(String from, String to, String message) {
        super(from, to, message);
    }

    /**
     * sends Email Notification
     */
    @Override
    public void sendNotification() {
        System.out.println("Sending email notification");
    }
}
