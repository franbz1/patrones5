package com.example.notifications.domain;

public interface NotificationChannel {
    void send(String recipient, String subject, String body);
}
