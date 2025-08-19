package com.example.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/send")
public class KafkaProducerTestController {

    private final KafkaTemplate<String, RiderLocation> kafkaTemplate;

    public KafkaProducerTestController(KafkaTemplate<String, RiderLocation> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping
    public String sendMessage(@RequestBody String message) {
        RiderLocation riderLocation = new RiderLocation(
                1L, "Alex", "Kenya"
        );
        kafkaTemplate.send("test-topic", riderLocation);
        return "Message sent: " + message;
    }
}
