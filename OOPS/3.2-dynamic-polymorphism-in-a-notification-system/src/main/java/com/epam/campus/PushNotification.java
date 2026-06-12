package com.epam.campus;

/*
 * subclass for Notification type Push
 */
public class PushNotification extends Notification{
    public PushNotification(String from, String to, String message) {
        super(from, to, message);
    }

    /*
     * sends Push Notification
     */
    @Override
    public void sendNotification() {
        System.out.println("Sending Push notification");
    }
}
