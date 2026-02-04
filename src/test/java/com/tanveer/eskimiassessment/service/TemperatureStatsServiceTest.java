package com.tanveer.eskimiassessment.service;

import com.tanveer.eskimiassessment.dto.TemperatureStatsResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TemperatureStatsServiceTest {

    @Test
    void calculate_parsesJsonAndComputesMinMaxAvg_andWords() {

        String fakeJson = """
            {
              "daily": {
                "temperature_2m_min": [10.0, 12.0, 11.0],
                "temperature_2m_max": [20.0, 18.0, 19.0]
              }
            }
            """;

        NumberToWordsService numberToWords = new NumberToWordsService();

        TemperatureStatsService service = new TemperatureStatsService(numberToWords) {
            @Override
            protected String fetchJson(String url) {
                return fakeJson;
            }
        };

        TemperatureStatsResponse res = service.calculate("18/01/2026", "20/01/2026");

        // min is smallest of mins(10.0)
        assertEquals(10.00, res.getMin(), 0.0001);
        // max is largest of maxs(20.0)
        assertEquals(20.00, res.getMax(), 0.0001);

        // daily means: (10+20)/2=15, (12+18)/2=15, (11+19)/2=15 => avg=15
        assertEquals(15.00, res.getAverage(), 0.0001);

        // Basic sanity: words are present and include sign prefix from your service
        assertNotNull(res.getMinText());
        assertNotNull(res.getMaxText());
        assertNotNull(res.getAverageText());

        assertTrue(res.getMinText().startsWith("positive"));
        assertTrue(res.getMaxText().startsWith("positive"));
        assertTrue(res.getAverageText().startsWith("positive"));
    }

    @Test
    void calculate_throwsWhenEndDateBeforeStartDate() {
        NumberToWordsService numberToWords = new NumberToWordsService();

        TemperatureStatsService service = new TemperatureStatsService(numberToWords) {
            @Override
            protected String fetchJson(String url) {
                fail("Should not call API when dates are invalid");
                return "";
            }
        };

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.calculate("20/01/2026", "18/01/2026")
        );

        assertTrue(ex.getMessage().toLowerCase().contains("enddate"));
    }

    @Test
    void calculate_throwsWhenWeatherApiHasNoArrays() {
        String badJson = """
            { "daily": { "temperature_2m_min": [], "temperature_2m_max": [] } }
            """;

        NumberToWordsService numberToWords = new NumberToWordsService();

        TemperatureStatsService service = new TemperatureStatsService(numberToWords) {
            @Override
            protected String fetchJson(String url) {
                return badJson;
            }
        };

        IllegalStateException ex = assertThrows(
                IllegalStateException.class,
                () -> service.calculate("18/01/2026", "20/01/2026")
        );

        assertTrue(ex.getMessage().toLowerCase().contains("no daily temperature data"));
    }
}