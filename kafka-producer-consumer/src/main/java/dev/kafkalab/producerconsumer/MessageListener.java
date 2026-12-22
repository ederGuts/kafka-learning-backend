package dev.kafkalab.producerconsumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.stereotype.Component;

@Component
public class MessageListener {

    private static final Logger logger = LoggerFactory.getLogger(MessageListener.class);

    @KafkaListener(topics = "${app.kafka.topic}")
    public void receive(ConsumerRecord<String, String> record) {
        logger.info("Consumed message: key={}, topic={}, partition={}, offset={}, value={}",
                record.key(),
                record.topic(),
                record.partition(),
                record.offset(),
                record.value());
    }
}