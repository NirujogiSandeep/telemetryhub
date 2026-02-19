package com.example.telemetryprocessor.kafka;

import com.example.telemetryprocessor.contract.TelemetryEvent;
import com.example.telemetryprocessor.repo.ProcessedTelemetryRepository;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.mockito.Mockito.*;

class TelemetryConsumerTest {

    @Test
    void savesProcessedTelemetry() {
        ProcessedTelemetryRepository repo = mock(ProcessedTelemetryRepository.class);
        TelemetryConsumer consumer = new TelemetryConsumer(repo);

        TelemetryEvent e = new TelemetryEvent();
        e.setId("1");
        e.setAssetId("A-100");
        e.setMetric("temperature");
        e.setValue(95.0);
        e.setCreatedAt(Instant.now());

        consumer.onMessage(e);

        verify(repo, times(1)).save(any());
    }
}
