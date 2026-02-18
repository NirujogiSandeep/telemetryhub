package com.example.telemetryapi.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document("telemetry_events")
public class TelemetryEvent {
    @Id
    private String id;

    private String assetId;
    private String metric;
    private double value;
    private Instant createdAt;

    public TelemetryEvent() {}

    public TelemetryEvent(String assetId, String metric, double value, Instant createdAt) {
        this.assetId = assetId;
        this.metric = metric;
        this.value = value;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public String getAssetId() { return assetId; }
    public String getMetric() { return metric; }
    public double getValue() { return value; }
    public Instant getCreatedAt() { return createdAt; }

    public void setId(String id) { this.id = id; }
    public void setAssetId(String assetId) { this.assetId = assetId; }
    public void setMetric(String metric) { this.metric = metric; }
    public void setValue(double value) { this.value = value; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
