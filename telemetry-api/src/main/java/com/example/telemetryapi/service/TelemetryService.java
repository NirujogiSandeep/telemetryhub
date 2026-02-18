package com.example.telemetryapi.service;

import com.example.telemetryapi.dto.TelemetryCreateRequest;
import com.example.telemetryapi.model.TelemetryEvent;
import com.example.telemetryapi.repo.TelemetryEventRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class TelemetryService {

    private final TelemetryEventRepository repo;
    private final KafkaTemplate<String, TelemetryEvent> kafkaTemplate;
    private final String topic;

    public TelemetryService(
            TelemetryEventRepository repo,
            KafkaTemplate<String, TelemetryEvent> kafkaTemplate,
            @Value("${telemetry.topic}") String topic
    ) {
        this.repo = repo;
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public TelemetryEvent createAndPublish(TelemetryCreateRequest req) {
        TelemetryEvent saved = repo.save(
                new TelemetryEvent(req.getAssetId(), req.getMetric(), req.getValue(), Instant.now())
        );

        // Keying by assetId is common in Kafka so same asset stays ordered per partition
        kafkaTemplate.send(topic, saved.getAssetId(), saved);

        return saved;
    }

    public TelemetryEvent getById(String id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Telemetry not found: " + id));
    }
}
