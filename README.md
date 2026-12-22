# Kafka Learning Backend

A small Spring Boot service for practicing Kafka producers and consumers.

## Requirements

- Java 17+
- Docker with Compose

## Start Kafka

Start the single-node Kafka broker in KRaft mode:

```bash
docker compose up -d
docker compose logs -f broker
```

The host can connect at `localhost:9092`. Other containers in this Compose project can connect at `broker:19092`. This starter keeps Kafka data in the container's writable layer; removing the container also removes that data.

Stop and remove the Kafka container:

```bash
docker compose down
```

## Build

```bash
./mvnw clean verify
```

## Run

With Kafka running, start the microservice:

```bash
./mvnw -pl kafka-producer-consumer spring-boot:run
```

The broker address and topic can be changed with `KAFKA_BOOTSTRAP_SERVERS` and `KAFKA_TOPIC`.

## Produce a message

```bash
curl -X POST http://localhost:8080/api/messages \
  -H 'Content-Type: application/json' \
  -d '{"key":"customer-42","message":"Hello Kafka"}'
```

The response includes the key, topic, partition, and offset assigned by Kafka. The consumer logs the same metadata for each received message. The topic is configured with three partitions; Spring creates it if missing or increases its partition count when the service starts. Health is available at `http://localhost:8080/actuator/health`.

Messages with the same key are routed to the same partition, preserving their order within that partition. The key does not name a partition; Kafka hashes it to choose one. That mapping can change if the topic's partition count changes.