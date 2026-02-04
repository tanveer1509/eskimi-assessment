package com.tanveer.eskimiassessment.service;

import org.springframework.stereotype.Service;

@Service
public class DaysBetweenService {
    // Returns absolute number of days between two DD/MM/YYYY dates (using custom parsing + serial-day conversion).
    public int daysBetween(String startDate, String endDate) {
        DateUtil.DateParts a = DateUtil.parseDdMmYyyy(startDate);
        DateUtil.DateParts b = DateUtil.parseDdMmYyyy(endDate);

        int serialA = DateUtil.toSerialDay(a);
        int serialB = DateUtil.toSerialDay(b);

        return Math.abs(serialB - serialA);
    }
}