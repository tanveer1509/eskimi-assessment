package com.tanveer.eskimiassessment.controller;

import com.tanveer.eskimiassessment.dto.TemperatureStatsRequest;
import com.tanveer.eskimiassessment.dto.TemperatureStatsResponse;
import com.tanveer.eskimiassessment.service.TemperatureStatsService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/temperature-stats")
public class TemperatureStatsController {

    private final TemperatureStatsService temperatureStatsService;

    public TemperatureStatsController(TemperatureStatsService temperatureStatsService) {
        this.temperatureStatsService = temperatureStatsService;
    }

    @PostMapping
    public TemperatureStatsResponse calculate(@Valid @RequestBody TemperatureStatsRequest request) {
        return temperatureStatsService.calculate(request.getStartDate(), request.getEndDate());
    }
}