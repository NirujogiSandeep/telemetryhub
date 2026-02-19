package com.example.telemetryprocessor.repo;

import com.example.telemetryprocessor.model.ProcessedTelemetry;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ProcessedTelemetryRepository extends MongoRepository<ProcessedTelemetry, String> {
    List<ProcessedTelemetry> findTop20ByOrderByProcessedAtDesc();
}
