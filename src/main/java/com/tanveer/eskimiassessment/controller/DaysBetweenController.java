package com.tanveer.eskimiassessment.controller;


import com.tanveer.eskimiassessment.dto.DaysBetweenRequest;
import com.tanveer.eskimiassessment.dto.DaysBetweenResponse;
import com.tanveer.eskimiassessment.service.DaysBetweenService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/days-between")
public class DaysBetweenController {
    private final DaysBetweenService daysBetweenService;

    public DaysBetweenController(DaysBetweenService daysBetweenService) {
        this.daysBetweenService = daysBetweenService;
    }

    @PostMapping
    public DaysBetweenResponse calculate(@Valid @RequestBody DaysBetweenRequest request) {
        int days = daysBetweenService.daysBetween(request.getStartDate(), request.getEndDate());
        return new DaysBetweenResponse(days);
    }
}
