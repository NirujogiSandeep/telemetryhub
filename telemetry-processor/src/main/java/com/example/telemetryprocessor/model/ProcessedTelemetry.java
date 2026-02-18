package com.example.telemetryprocessor.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document("processed_telemetry")
public class ProcessedTelemetry {
    @Id
    private String id;

    private String sourceEventId;
    private String assetId;
    private String metric;
    private double value;
    private String severity;
    private Instant processedAt;

    public ProcessedTelemetry() {}

    public ProcessedTelemetry(String sourceEventId, String assetId, String metric, double value,
                              String severity, Instant processedAt) {
        this.sourceEventId = sourceEventId;
        this.assetId = assetId;
        this.metric = metric;
        this.value = value;
        this.severity = severity;
        this.processedAt = processedAt;
    }

    public String getId() { return id; }
    public String getSourceEventId() { return sourceEventId; }
    public String getAssetId() { return assetId; }
    public String getMetric() { return metric; }
    public double getValue() { return value; }
    public String getSeverity() { return severity; }
    public Instant getProcessedAt() { return processedAt; }

    public void setId(String id) { this.id = id; }
    public void setSourceEventId(String sourceEventId) { this.sourceEventId = sourceEventId; }
    public void setAssetId(String assetId) { this.assetId = assetId; }
    public void setMetric(String metric) { this.metric = metric; }
    public void setValue(double value) { this.value = value; }
    public void setSeverity(String severity) { this.severity = severity; }
    public void setProcessedAt(Instant processedAt) { this.processedAt = processedAt; }
}
