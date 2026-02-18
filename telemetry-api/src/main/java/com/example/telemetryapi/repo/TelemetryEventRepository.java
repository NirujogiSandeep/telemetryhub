package com.example.telemetryapi.repo;

import com.example.telemetryapi.model.TelemetryEvent;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TelemetryEventRepository extends MongoRepository<TelemetryEvent, String> {
}
