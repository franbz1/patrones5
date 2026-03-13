package com.example.notifications.adapters;

import com.example.notifications.domain.NotificationChannel;
import com.example.notifications.external.FirebaseSdk;

public class FirebasePushAdapter implements NotificationChannel {
    private final FirebaseSdk firebaseSdk;

    public FirebasePushAdapter(FirebaseSdk firebaseSdk) {
        this.firebaseSdk = firebaseSdk;
    }

    @Override
    public void send(String recipient, String subject, String body) {
        String payload = subject + ": " + body;
        firebaseSdk.push(recipient, payload);
    }
}
