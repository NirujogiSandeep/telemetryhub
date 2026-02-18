package com.example.telemetryapi.controller;

import com.example.telemetryapi.dto.TelemetryCreateRequest;
import com.example.telemetryapi.model.TelemetryEvent;
import com.example.telemetryapi.service.TelemetryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/telemetry")
public class TelemetryController {

    private final TelemetryService service;

    public TelemetryController(TelemetryService service) {
        this.service = service;
    }

    @PostMapping
    public TelemetryEvent create(@Valid @RequestBody TelemetryCreateRequest req) {
        return service.createAndPublish(req);
    }

    @GetMapping("/{id}")
    public TelemetryEvent get(@PathVariable String id) {
        return service.getById(id);
    }
}
