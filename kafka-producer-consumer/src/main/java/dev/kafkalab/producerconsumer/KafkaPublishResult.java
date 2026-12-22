package dev.kafkalab.producerconsumer;

public record KafkaPublishResult(String key, String topic, int partition, long offset) {
}