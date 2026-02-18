package com.example.telemetryprocessor.kafka;

import com.example.telemetryprocessor.contract.TelemetryEvent;
import com.example.telemetryprocessor.model.ProcessedTelemetry;
import com.example.telemetryprocessor.repo.ProcessedTelemetryRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class TelemetryConsumer {

    private final ProcessedTelemetryRepository repo;

    public TelemetryConsumer(ProcessedTelemetryRepository repo) {
        this.repo = repo;
    }

    @KafkaListener(topics = "${telemetry.topic}")
    public void onMessage(TelemetryEvent event) {
        String severity = deriveSeverity(event.getMetric(), event.getValue());

        ProcessedTelemetry processed = new ProcessedTelemetry(
                event.getId(),
                event.getAssetId(),
                event.getMetric(),
                event.getValue(),
                severity,
                Instant.now()
        );

        repo.save(processed);
    }

    private String deriveSeverity(String metric, double value) {
        // Simple rule just to demonstrate “business logic”
        if ("temperature".equalsIgnoreCase(metric) && value >= 90) return "HIGH";
        if ("temperature".equalsIgnoreCase(metric) && value >= 80) return "MEDIUM";
        return "LOW";
    }
}
