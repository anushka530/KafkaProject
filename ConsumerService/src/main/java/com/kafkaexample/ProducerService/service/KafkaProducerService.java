package com.kafkaexample.ProducerService.service;

import com.kafkaexample.ProducerService.model.Course;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {
    private String message;
    @KafkaListener(topics="kafka-topic",groupId = "consumer-group-2")
    public void consume(Course course)
    {
        message = course + " Got the data from kafka";
        System.out.println(message);
    }

    public String getMessage() {
        return message;
    }
}
