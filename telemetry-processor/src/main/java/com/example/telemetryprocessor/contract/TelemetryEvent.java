package com.example.telemetryprocessor.contract;

import java.time.Instant;

public class TelemetryEvent {
    private String id;
    private String assetId;
    private String metric;
    private double value;
    private Instant createdAt;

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
