package com.example.telemetryapi.graphql;

import com.example.telemetryapi.model.TelemetryEvent;
import com.example.telemetryapi.service.TelemetryService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class TelemetryGraphqlController {

    private final TelemetryService service;

    public TelemetryGraphqlController(TelemetryService service) {
        this.service = service;
    }

    @QueryMapping
    public TelemetryEvent telemetryById(@Argument String id) {
        return service.getById(id);
    }
}
