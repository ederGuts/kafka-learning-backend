package dev.kafkalab.producerconsumer;

import java.util.concurrent.CompletableFuture;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final KafkaMessageService messageService;

    public MessageController(KafkaMessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public CompletableFuture<ResponseEntity<PublishedMessage>> publish(
            @RequestBody PublishMessageRequest request) {
        if (request.key() == null || request.key().isBlank()
            || request.message() == null || request.message().isBlank()) {
            return CompletableFuture.completedFuture(ResponseEntity.badRequest().build());
        }

        return messageService.publish(request.key(), request.message())
                .thenApply(result -> ResponseEntity.accepted().body(new PublishedMessage(
                        result.key(),
                        result.topic(),
                        result.partition(),
                        result.offset())));
    }

    public record PublishMessageRequest(String key, String message) {
    }

    public record PublishedMessage(String key, String topic, int partition, long offset) {
    }
}