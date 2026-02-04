package com.tanveer.eskimiassessment.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NumberToWordsServiceTest {

    private final NumberToWordsService service = new NumberToWordsService();

    @Test
    void convertsWholeNumbers() {
        assertEquals("thirty six", service.convert("36"));
        assertEquals("one hundred five", service.convert("105"));
        assertEquals("zero", service.convert("0"));
    }

    @Test
    void convertsDecimals_digitByDigit() {
        assertEquals("thirty six point four zero", service.convert("36.40"));
    }
}