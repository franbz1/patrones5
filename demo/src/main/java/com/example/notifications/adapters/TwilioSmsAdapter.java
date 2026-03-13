package com.example.notifications.adapters;

import com.example.notifications.domain.NotificationChannel;
import com.example.notifications.external.TwilioSdk;

public class TwilioSmsAdapter implements NotificationChannel {
    private final TwilioSdk twilioSdk;

    public TwilioSmsAdapter(TwilioSdk twilioSdk) {
        this.twilioSdk = twilioSdk;
    }

    @Override
    public void send(String recipient, String subject, String body) {
        String text = subject + " - " + body;
        twilioSdk.sendSms(recipient, text);
    }
}
