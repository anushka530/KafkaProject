package com.kafkaexample.ProducerService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.kafkaexample.ProducerService.service.KafkaProducerService;

@RestController
@RequestMapping("/kafka")
public class KafkaProducerController {
    @Autowired
    private KafkaProducerService service;

    @GetMapping("/get-course")
    public ResponseEntity<String> getCourse()
    {
        String response = service.getMessage( );
        return new ResponseEntity<String>(response, HttpStatus.OK);
    }
}
