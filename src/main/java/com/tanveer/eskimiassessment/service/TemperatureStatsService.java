package com.tanveer.eskimiassessment.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tanveer.eskimiassessment.dto.TemperatureStatsResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class TemperatureStatsService {

    // Dhaka
    private static final double DHAKA_LAT = 23.7104;
    private static final double DHAKA_LON = 90.4074;

    private static final String OPEN_METEO_BASE =
            "https://historical-forecast-api.open-meteo.com/v1/forecast";

    private final RestClient restClient = RestClient.create();
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final NumberToWordsService numberToWordsService;

    public TemperatureStatsService(NumberToWordsService numberToWordsService) {
        this.numberToWordsService = numberToWordsService;
    }

    public TemperatureStatsResponse calculate(String startDate, String endDate) {

        // Reusing Task 1 parsing + validation
        DateUtil.DateParts start = DateUtil.parseDdMmYyyy(startDate);
        DateUtil.DateParts end = DateUtil.parseDdMmYyyy(endDate);

        if (DateUtil.toSerialDay(end) < DateUtil.toSerialDay(start)) {
            throw new IllegalArgumentException("endDate must be the same as or after startDate");
        }

        String startIso = DateUtil.toIsoDate(start);
        String endIso = DateUtil.toIsoDate(end);

        String url = UriComponentsBuilder
                .fromUriString(OPEN_METEO_BASE)
                .queryParam("latitude", DHAKA_LAT)
                .queryParam("longitude", DHAKA_LON)
                .queryParam("start_date", startIso)
                .queryParam("end_date", endIso)
                .queryParam("daily", "temperature_2m_max,temperature_2m_min")
                .queryParam("timezone", "Asia/Dhaka")
                .build()
                .toUriString();

        String json = fetchJson(url);

        try {
            JsonNode root = objectMapper.readTree(json);
            JsonNode daily = root.path("daily");

            JsonNode minsNode = daily.path("temperature_2m_min");
            JsonNode maxsNode = daily.path("temperature_2m_max");

            if (!minsNode.isArray() || !maxsNode.isArray() || minsNode.size() == 0 || maxsNode.size() == 0) {
                throw new IllegalStateException("Weather API returned no daily temperature data");
            }
            if (minsNode.size() != maxsNode.size()) {
                throw new IllegalStateException("Weather API daily min/max arrays have different lengths");
            }

            double min = Double.POSITIVE_INFINITY;
            double max = Double.NEGATIVE_INFINITY;
            double sumDailyMeans = 0.0;

            for (int i = 0; i < minsNode.size(); i++) {
                double dayMin = minsNode.get(i).asDouble();
                double dayMax = maxsNode.get(i).asDouble();

                if (dayMin < min) min = dayMin;
                if (dayMax > max) max = dayMax;

                sumDailyMeans += (dayMin + dayMax) / 2.0;
            }

            double avg = sumDailyMeans / minsNode.size();

            double minR = round2(min);
            double maxR = round2(max);
            double avgR = round2(avg);

            String minText = toSignedWords(minR);
            String maxText = toSignedWords(maxR);
            String avgText = toSignedWords(avgR);

            return new TemperatureStatsResponse(minR, maxR, avgR, minText, maxText, avgText);

        } catch (IllegalStateException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalStateException("Failed to parse weather API response", e);
        }
    }

    protected String fetchJson(String url) {
        return restClient.get()
                .uri(url)
                .retrieve()
                .body(String.class);
    }

    private static double round2(double v) {
        return BigDecimal.valueOf(v)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }

    private String toSignedWords(double v) {
        if (v == 0.0) return "zero";

        String sign = v < 0 ? "minus " : "positive ";

        BigDecimal abs = BigDecimal.valueOf(v)
                .abs()
                .setScale(2, RoundingMode.HALF_UP);

        String s = abs.stripTrailingZeros().toPlainString();

        return sign + numberToWordsService.convert(s);
    }
}