package com.example.notifications.domain;

public abstract class Notification {
    protected final NotificationChannel channel;

    protected Notification(NotificationChannel channel) {
        this.channel = channel;
    }

    public abstract void notifyUser(String recipient, String message);
}
