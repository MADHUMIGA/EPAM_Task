package com.epam.campus;

/**
 * Concrete implementation for sending SMS
 */
public class SmsSender implements INotificationSender {

    /**
     * send message through sms
     * @param recipient name of receiver
     * @param message message to be sent
     */
    @Override
    public void send(String recipient, String message) {
        if (recipient == null || recipient.isBlank() || message == null || message.isBlank()) {
            throw new IllegalArgumentException("Recipient and message cannot be empty");
        }
        System.out.println("Sending SMS to " + recipient + ": " + message);
        // Here you could integrate real SMS API
    }
}
