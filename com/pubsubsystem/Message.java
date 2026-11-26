package com.pubsubsystem;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Objects;

public class Message {
    Instant timestamp;
    String payload;

    public Message(String payload){
        this.timestamp=Instant.now();
        this.payload= Objects.requireNonNull(payload,"Payload cannot be null");
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getPayload() {
        return payload;
    }

    @Override
    public String toString() {
        return "Message{" +
                "timestamp=" + timestamp +
                ", payload='" + payload + '\'' +
                '}';
    }
}
