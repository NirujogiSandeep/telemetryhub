package com.example.telemetryapi.dto;

import jakarta.validation.constraints.NotBlank;

public class TelemetryCreateRequest {
    @NotBlank
    private String assetId;

    @NotBlank
    private String metric;

    private double value;

    public String getAssetId() { return assetId; }
    public String getMetric() { return metric; }
    public double getValue() { return value; }

    public void setAssetId(String assetId) { this.assetId = assetId; }
    public void setMetric(String metric) { this.metric = metric; }
    public void setValue(double value) { this.value = value; }
}
