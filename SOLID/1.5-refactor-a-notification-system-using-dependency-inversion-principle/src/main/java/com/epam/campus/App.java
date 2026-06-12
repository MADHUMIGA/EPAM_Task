package com.epam.campus;

/**
 * Refactored a Notification System using Dependency Inversion Principle
 */
import java.util.*;

public class App {
    public static void main(String[] args) {
        INotificationSender emailSender = new EmailSender();
        INotificationSender smsSender = new SmsSender();

        // Inject dependencies into high-level module
        NotificationService notificationService = new NotificationService(
                Arrays.asList(emailSender, smsSender)
        );

        notificationService.sendNotification("user@example.com", "Your order has been shipped!");
        notificationService.sendNotification("1234567890", "Your OTP is 54321");
    }
}

