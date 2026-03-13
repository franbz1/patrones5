package com.example.notifications.external;

import java.util.function.Consumer;

public class FirebaseSdk {
    private final Consumer<String> output;

    public FirebaseSdk() {
        this(System.out::println);
    }

    public FirebaseSdk(Consumer<String> output) {
        this.output = output;
    }

    public void push(String userId, String payload) {
        output.accept("Firebase Push -> " + userId + " | " + payload);
    }
}
