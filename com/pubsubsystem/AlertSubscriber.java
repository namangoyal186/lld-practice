package com.pubsubsystem;

import java.util.Objects;

public class AlertSubscriber implements Subscriber{

    String id;

    public AlertSubscriber(String id) {
        this.id = Objects.requireNonNull(id, "AlertSubscriber id cannot be null");
    }

    public String getId() {
        return id;
    }

    @Override
    public void onMessage(Message message) {
        System.out.println("[ALERT - " + id + " @ " + message.getTimestamp() + "] " + message.getPayload());
    }
}
