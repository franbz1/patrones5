package com.example.notifications.adapters;

import com.example.notifications.domain.NotificationChannel;
import com.example.notifications.external.SendGridSdk;

public class SendGridEmailAdapter implements NotificationChannel {
    private final SendGridSdk sendGridSdk;

    public SendGridEmailAdapter(SendGridSdk sendGridSdk) {
        this.sendGridSdk = sendGridSdk;
    }

    @Override
    public void send(String recipient, String subject, String body) {
        sendGridSdk.sendEmail(recipient, subject, body);
    }
}
