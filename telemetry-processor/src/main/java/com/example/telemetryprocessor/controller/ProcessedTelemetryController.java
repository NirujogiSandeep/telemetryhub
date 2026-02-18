package com.example.telemetryprocessor.controller;

import com.example.telemetryprocessor.model.ProcessedTelemetry;
import com.example.telemetryprocessor.repo.ProcessedTelemetryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/processed")
public class ProcessedTelemetryController {

    private final ProcessedTelemetryRepository repo;

    public ProcessedTelemetryController(ProcessedTelemetryRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/recent")
    public List<ProcessedTelemetry> recent() {
        return repo.findTop20ByOrderByProcessedAtDesc();
    }
}
