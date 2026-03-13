package com.example.notifications.domain;

public class MarketingNotification extends Notification {
    private final String templatePrefix = "[MARKETING]";

    public MarketingNotification(NotificationChannel channel) {
        super(channel);
    }

    @Override
    public void notifyUser(String recipient, String message) {
        String subject = "Special Offer";
        String body = templatePrefix + " " + message;
        channel.send(recipient, subject, body);
    }
}
