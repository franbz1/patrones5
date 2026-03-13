package com.example.notifications;

import com.example.notifications.adapters.FirebasePushAdapter;
import com.example.notifications.adapters.SendGridEmailAdapter;
import com.example.notifications.adapters.TwilioSmsAdapter;
import com.example.notifications.domain.MarketingNotification;
import com.example.notifications.domain.Notification;
import com.example.notifications.domain.NotificationChannel;
import com.example.notifications.domain.OrderNotification;
import com.example.notifications.domain.SecurityNotification;
import com.example.notifications.external.FirebaseSdk;
import com.example.notifications.external.SendGridSdk;
import com.example.notifications.external.TwilioSdk;

public class App {
    public static void main(String[] args) {
        NotificationChannel smsChannel = new TwilioSmsAdapter(new TwilioSdk());
        NotificationChannel emailChannel = new SendGridEmailAdapter(new SendGridSdk());
        NotificationChannel pushChannel = new FirebasePushAdapter(new FirebaseSdk());

        Notification orderByEmail = new OrderNotification(emailChannel);
        Notification securityBySms = new SecurityNotification(smsChannel);
        Notification securityByPush = new SecurityNotification(pushChannel);
        Notification marketingByEmail = new MarketingNotification(emailChannel);

        orderByEmail.notifyUser("user@mail.com", "Your order #1042 has been shipped.");
        securityBySms.notifyUser("+573001234567", "New login detected from a new device.");
        securityByPush.notifyUser("user-42", "Password changed successfully.");
        marketingByEmail.notifyUser("promo@mail.com", "Weekend discount: 30% off on selected products.");
    }
}
