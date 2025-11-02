package com.gcp.pub.controller;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gcp.pub.model.Transaction;
import com.google.cloud.spring.pubsub.core.PubSubTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PublishController {

    @Autowired
    private PubSubTemplate pubSubTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @PostMapping("/publish")
    public String publishMessage(@RequestBody Transaction trnx) throws JsonProcessingException {
        String message = objectMapper.writeValueAsString(trnx);
        pubSubTemplate.publish("my-topic", message);
        return "Message published !";
    }
}
