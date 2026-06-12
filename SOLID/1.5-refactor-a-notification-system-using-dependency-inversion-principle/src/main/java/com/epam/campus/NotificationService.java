package com.epam.campus;

import java.util.Collections;
import java.util.List;

/**
 * High-level notification service
 * Depends on abstraction INotificationSender
 */
public class NotificationService {

    private final List<INotificationSender> senders;


    /**
     * validates the list if it is null
     * @param senders list of sender
     */
    public NotificationService(List<INotificationSender> senders) {
        if (senders == null || senders.isEmpty()) {
            throw new IllegalArgumentException("At least one notification sender must be provided");
        }
        this.senders = senders;
    }

    /**
     * Sends a notification through all registered senders
     * @param recipient the recipient
     * @param message the message content
     */
    public void sendNotification(String recipient, String message) {
        for (INotificationSender sender : senders) {
            sender.send(recipient, message);
        }
    }
}
