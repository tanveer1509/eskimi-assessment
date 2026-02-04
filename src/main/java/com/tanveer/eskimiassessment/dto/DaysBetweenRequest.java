package com.tanveer.eskimiassessment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class DaysBetweenRequest {
    @NotBlank
    @Pattern(
            regexp = "\\d{2}/\\d{2}/\\d{4}",
            message = "startDate must be in DD/MM/YYYY format"
    )
    private String startDate;

    @NotBlank
    @Pattern(
            regexp = "\\d{2}/\\d{2}/\\d{4}",
            message = "endDate must be in DD/MM/YYYY format"

    )
    private String endDate;

    public DaysBetweenRequest() {}

    public DaysBetweenRequest(String startDate, String endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
}

