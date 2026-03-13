package com.example.notifications.external;

import java.util.function.Consumer;

public class TwilioSdk {
    private final Consumer<String> output;

    public TwilioSdk() {
        this(System.out::println);
    }

    public TwilioSdk(Consumer<String> output) {
        this.output = output;
    }

    public void sendSms(String phoneNumber, String text) {
        output.accept("Twilio SMS -> " + phoneNumber + " | " + text);
    }
}
