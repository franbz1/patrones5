package com.example.notifications.external;

import java.util.function.Consumer;

public class SendGridSdk {
    private final Consumer<String> output;

    public SendGridSdk() {
        this(System.out::println);
    }

    public SendGridSdk(Consumer<String> output) {
        this.output = output;
    }

    public void sendEmail(String email, String subject, String content) {
        output.accept("SendGrid Email -> " + email + " | " + subject + " | " + content);
    }
}
