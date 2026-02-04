package com.tanveer.eskimiassessment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class NumberToWordsRequest {

    @NotBlank
    @Pattern(
            regexp = "^\\d{1,3}(\\.\\d{1,2})?$",
            message = "number must be 0...999 with up to 2 decimals"
    )
    private String number;

    public NumberToWordsRequest() {}

    public NumberToWordsRequest(String number) {
        this.number = number;
    }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
}
