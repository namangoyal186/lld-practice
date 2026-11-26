package com.pubsubsystem;

import java.util.Objects;

public class NewsSubscriber implements Subscriber{

    String id;

    public NewsSubscriber(String id) {
        this.id = Objects.requireNonNull(id, "NewsSubscriber id cannot be null");
    }

    public String getId() {
        return id;
    }

    @Override
    public void onMessage(Message message) {
        System.out.println("[NEWS - " + id + " @ " + message.getTimestamp() + "] " + message.getPayload());
    }
}
