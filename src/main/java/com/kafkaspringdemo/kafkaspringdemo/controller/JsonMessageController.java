package com.kafkaspringdemo.kafkaspringdemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kafkaspringdemo.kafkaspringdemo.kafka.JsonKafkaProducer;
import com.kafkaspringdemo.kafkaspringdemo.payload.User;

@RestController
@RequestMapping("/kafka")
public class JsonMessageController {

    @Autowired
    private JsonKafkaProducer kafkaProducer;

    @PostMapping("/publishJson")
    public ResponseEntity<String> publish(@RequestBody User user){
        kafkaProducer.sendMessage(user);
        return new ResponseEntity<>("Json message sent to kafka topic", HttpStatus.OK);
    }


    
}
