package com.tanveer.eskimiassessment.dto;

public class DaysBetweenResponse {
    private int days;

    public DaysBetweenResponse () {}

    public DaysBetweenResponse (int days) {
        this.days = days;
    }

    public int getDays() { return days; }
    public void setDays(int days) { this.days = days; }
}
