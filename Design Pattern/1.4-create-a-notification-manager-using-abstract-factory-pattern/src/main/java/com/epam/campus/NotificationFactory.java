package com.epam.campus;

public interface NotificationFactory {
    Notification createNotification(String type,String from, String to, String message);
}
