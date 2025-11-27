package com.example.demo;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final TransactionProducer producerService;

    public MessageController(TransactionProducer producerService) {
        this.producerService = producerService;
    }

    @PostMapping
    public String publish(@RequestBody MessageRequest request) {
        producerService.send(request.getMessage());
        return "Message sent to Kafka!";
    }
}
