package dev.kafkalab.producerconsumer;

import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessageService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String topic;

    public KafkaMessageService(
            KafkaTemplate<String, String> kafkaTemplate,
            @Value("${app.kafka.topic}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public CompletableFuture<KafkaPublishResult> publish(String key, String message) {
        return kafkaTemplate.send(topic, key, message)
                .thenApply(this::toPublishResult);
    }

    private KafkaPublishResult toPublishResult(SendResult<String, String> result) {
        return new KafkaPublishResult(
                result.getProducerRecord().key(),
                topic,
                result.getRecordMetadata().partition(),
                result.getRecordMetadata().offset());
    }
}