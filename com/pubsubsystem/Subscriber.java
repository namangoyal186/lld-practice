package com.pubsubsystem;

public interface Subscriber {
    public void onMessage(Message message);
}
