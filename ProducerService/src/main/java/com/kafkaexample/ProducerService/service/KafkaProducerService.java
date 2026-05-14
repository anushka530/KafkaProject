package com.kafkaexample.ProducerService.service;

import com.kafkaexample.ProducerService.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.kafka.core.KafkaTemplate;

@Service
public class KafkaProducerService {
    @Autowired
    private KafkaTemplate<String, Course> kafkaTemplate;
    public String sendMessage(Course course)
    {
        kafkaTemplate.send("kafka-topic","course",course);
        return "Course message sent to kafka server";
    }
}
