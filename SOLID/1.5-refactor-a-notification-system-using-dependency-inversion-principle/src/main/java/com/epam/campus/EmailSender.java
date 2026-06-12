package com.epam.campus;

/**
 * Concrete implementation for sending emails
 */
public class EmailSender implements INotificationSender {


    /**
     * send message through email
     * @param recipient email of receiver
     * @param message email to be sent
     */
    @Override
    public void send(String recipient, String message) {
        // Validate email
        try {
            Validator.validateEmail(recipient);
        } catch (IllegalArgumentException e) {
            System.out.println("Failed to send email: " + e.getMessage());
            return;
        }

        if (message == null || message.isBlank()) {
            System.out.println("Failed to send email: Message cannot be empty");
            return;
        }

        // Simulate sending email
        System.out.println("Sending Email to " + recipient + ": " + message);
    }
}
