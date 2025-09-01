package com.husain707.reactive.growth.ecom.catalog.admin.kafka;

import com.husain707.reactive.growth.ecom.catalog.admin.kafka.payload.CategoryEventPayload;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryKafkaProducer {

    @Value("${kafka.topic.category.update}")
    private String topicName;

    private final KafkaTemplate<String, CategoryEventPayload> kafkaTemplate;

    public void sendMessage(CategoryEventPayload payload) {
        log.info("Sending category update event to kafka topic: {}, payload: {}", topicName, payload);
        kafkaTemplate.send(topicName, payload);
    }
}