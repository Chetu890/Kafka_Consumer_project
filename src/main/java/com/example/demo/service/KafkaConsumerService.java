package com.example.demo.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.demo.model.Order;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "order-topic", groupId = "order-group", concurrency = "5")
    public void consume(Order order) {

        System.out.println("Consumed Order: " + order);

        // simulate processing
        processOrder(order);
    }

    private void processOrder(Order order) {
        System.out.println("Processing Order: " + order.getOrderId());
    }
}