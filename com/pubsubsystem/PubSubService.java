package com.pubsubsystem;
import com.coffeevendingmachine.ToppingType;

import java.util.*;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class PubSubService {
    ExecutorService deliveryExecutor;
    Map<String,Topic> topicRegistry;

    public PubSubService(){
        this(Executors.newCachedThreadPool());
    }

    public PubSubService(ExecutorService deliveryExecutor){
        this.deliveryExecutor=Objects.requireNonNull(deliveryExecutor,"Delivery Executor cannot be null");
        this.topicRegistry= new ConcurrentHashMap<>();
    }


    public void publish(String topicName, Message message){
        Topic topic = getTopicOrThrow(topicName);
        if(deliveryExecutor.isShutdown()){
            throw new IllegalStateException("Pub Sub Service has been shut down");
        }
        topic.broadcast(message);
    }

    public void createTopic(String topicName){
        topicRegistry.putIfAbsent(topicName, new Topic(topicName,deliveryExecutor));
    }

    public void shutdown(){
        deliveryExecutor.shutdown();
        try {
            if (!deliveryExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                deliveryExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            deliveryExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    public void subscribe(String topicName, Subscriber subscriber){
        Topic topic = topicRegistry.get(topicName);
        topic.addSubscriber(subscriber);
    }

    public void unsubscribe(String topicName, Subscriber subscriber){
        Topic topic = topicRegistry.get(topicName);
        topic.removeSubscriber(subscriber);
    }

    public Topic getTopicOrThrow(String topicName){
        Topic topic = topicRegistry.get(topicName);
        if(topic==null){
            throw new IllegalArgumentException("Topic name does not exist");
        }
        return topic;
    }



}
