package com.example.notifications.domain;

public class SecurityNotification extends Notification {
    private final String templatePrefix = "[SECURITY]";

    public SecurityNotification(NotificationChannel channel) {
        super(channel);
    }

    @Override
    public void notifyUser(String recipient, String message) {
        String subject = "Security Alert";
        String body = templatePrefix + " " + message;
        channel.send(recipient, subject, body);
    }
}
