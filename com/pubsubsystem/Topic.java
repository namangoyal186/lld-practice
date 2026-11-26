package com.pubsubsystem;

import java.util.Objects;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

public class Topic {
    Set<Subscriber> subscribers;
    ExecutorService deliveryExecutor;
    String topicName;

    public Topic(String topicName, ExecutorService deliveryExecutor){
        this.deliveryExecutor= Objects.requireNonNull(deliveryExecutor,"ExecutorService cannot be null");
        this.topicName=Objects.requireNonNull(topicName,"Topic Name cannot be null");
        this.subscribers= ConcurrentHashMap.newKeySet();
    }

    public String getTopicName(){
        return topicName;
    }

    public void addSubscriber(Subscriber subscriber){
        subscribers.add(subscriber);
    }

    public void removeSubscriber(Subscriber subscriber){
        subscribers.remove(subscriber);
    }

    public void broadcast(Message message){
        for(Subscriber subscriber:subscribers){
            deliveryExecutor.submit(()->{
               try{
                   subscriber.onMessage(message);
               }
               catch(Exception e){
                   System.out.println("Failed to deliver message on topic " + topicName + " " + e.getMessage());
               }
            });
        }
    }
}
