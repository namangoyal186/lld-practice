package com.pubsubsystem;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PubSubDemo {
    public static void main(String[] args) throws InterruptedException {
        PubSubService pubSubService = new PubSubService(Executors.newFixedThreadPool(4));

        pubSubService.createTopic("news");
        pubSubService.createTopic("alerts");

        Subscriber subscriber1 = new AlertSubscriber("Alert-Subscriber-1");
        Subscriber subscriber2 = new AlertSubscriber("Alert-Subscriber-2");
        Subscriber subscriber3 = new NewsSubscriber("News-Subscriber-1");

        pubSubService.subscribe("alerts",subscriber1);
        pubSubService.subscribe("alerts",subscriber2);
        pubSubService.subscribe("news",subscriber3);

        pubSubService.publish("alerts", new Message("CPU usage exceeded 90%"));
        pubSubService.publish("news", new Message("Java release notes published"));

        Thread.sleep(300);

        pubSubService.unsubscribe("alerts",subscriber2);
        pubSubService.publish("alerts", new Message("CPU usage stabilized"));

        Thread.sleep(300);
        pubSubService.shutdown();


    }
}
