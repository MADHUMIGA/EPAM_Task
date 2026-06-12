package com.epam.campus;

/**
 * Abstraction for sending notifications
 */
public interface INotificationSender {
    void send(String recipient, String message);
}
