package com.tanveer.eskimiassessment.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DaysBetweenServiceTest {

    private final DaysBetweenService service = new DaysBetweenService();

    @Test
    void sameDate_isZero() {
        assertEquals(0, service.daysBetween("01/01/2026", "01/01/2026"));
    }

    @Test
    void normalRange_works() {
        assertEquals(2, service.daysBetween("31/01/2026", "02/02/2026"));
    }

    @Test
    void leapYearRange_works() {
        // 2024 is leap year: Feb 28 -> Mar 1 is 2 days difference
        assertEquals(2, service.daysBetween("28/02/2024", "01/03/2024"));
    }

    @Test
    void invalidDate_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> service.daysBetween("31/02/2026", "02/02/2026"));
    }
}