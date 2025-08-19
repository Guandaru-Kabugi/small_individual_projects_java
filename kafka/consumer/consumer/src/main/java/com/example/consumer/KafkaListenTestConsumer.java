package com.example.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaListenTestConsumer {

    @KafkaListener(topics = "test-topic", groupId = "test-group")
    public void listenMessage(RiderLocation riderLocation) {

        System.out.println("Message received: " + riderLocation.getLocation()
        + " ID: " + riderLocation.getId() + " Rider Name: " + riderLocation.getRiderName());
    }
}
