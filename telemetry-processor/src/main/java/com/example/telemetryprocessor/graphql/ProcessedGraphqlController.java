package com.example.telemetryprocessor.graphql;

import com.example.telemetryprocessor.model.ProcessedTelemetry;
import com.example.telemetryprocessor.repo.ProcessedTelemetryRepository;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class ProcessedGraphqlController {

    private final ProcessedTelemetryRepository repo;

    public ProcessedGraphqlController(ProcessedTelemetryRepository repo) {
        this.repo = repo;
    }

    @QueryMapping
    public List<ProcessedTelemetry> recentProcessed() {
        return repo.findTop20ByOrderByProcessedAtDesc();
    }
}
