package com.tanveer.eskimiassessment.dto;

public class TemperatureStatsResponse {
    private double min;
    private double max;
    private double average;

    private String minText;
    private String maxText;
    private String averageText;

    public TemperatureStatsResponse() {}

    public TemperatureStatsResponse (double min, double max, double average, String minText, String maxText, String averageText) {

        this.min = min;
        this.max = max;
        this.average = average;
        this.minText = minText;
        this.maxText = maxText;
        this.averageText = averageText;
    }

    public double getMin() { return min; }
    public void setMin(double min) { this.min = min; }

    public double getMax() { return max; }
    public void setMax(double max) { this.max = max; }

    public double getAverage() { return average; }
    public void setAverage(double average) { this.average = average; }

    public String getMinText() { return minText; }
    public void setMinText(String minText) { this.minText = minText; }

    public String getMaxText() { return maxText; }
    public void setMaxText(String maxText) { this.maxText = maxText; }

    public String getAverageText() { return averageText; }
    public void setAverageText(String averageText) { this.averageText = averageText; }
}
