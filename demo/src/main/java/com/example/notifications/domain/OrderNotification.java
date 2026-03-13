package com.example.notifications.domain;

public class OrderNotification extends Notification {
    private final String templatePrefix = "[ORDER]";

    public OrderNotification(NotificationChannel channel) {
        super(channel);
    }

    @Override
    public void notifyUser(String recipient, String message) {
        String subject = "Order Update";
        String body = templatePrefix + " " + message;
        channel.send(recipient, subject, body);
    }
}
