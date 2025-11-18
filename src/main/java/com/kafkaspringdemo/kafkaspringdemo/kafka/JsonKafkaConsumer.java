package com.kafkaspringdemo.kafkaspringdemo.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.kafkaspringdemo.kafkaspringdemo.payload.User;

@Service
public class JsonKafkaConsumer {

    private Logger LOGGER = LoggerFactory.getLogger(JsonKafkaConsumer.class);

    @KafkaListener(topics = "${spring.kafka.topic-json.name}", groupId = "myGroup")
    public void consume(User user){
        LOGGER.info("Json object received --> {}", user.toString());
    }
    
}
