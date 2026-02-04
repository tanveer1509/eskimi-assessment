package com.tanveer.eskimiassessment.service;

public final class DateUtil {
    private DateUtil() {}

    public static class DateParts {
        public final int d, m, y;
        public DateParts(int d, int m, int y) { this.d = d; this.m = m; this.y = y; }
    }

    // Parses a date in DD/MM/YYYY format
    public static DateParts parseDdMmYyyy(String s) {
        if (s == null || s.length() != 10 || s.charAt(2) != '/' || s.charAt(5) != '/') {
            throw new IllegalArgumentException("Date must be in DD/MM/YYYY format: " + s);
        }
        int d = parse2Digits(s, 0);
        int m = parse2Digits(s, 3);
        int y = parse4Digits(s, 6);

        DateParts p = new DateParts(d, m, y);
        validateDate(p);
        return p;
    }

    public static String toIsoDate(DateParts p) {
        // YYYY-MM-DD
        return pad4(p.y) + "-" + pad2(p.m) + "-" + pad2(p.d);
    }

    private static int parse2Digits(String s, int i) {
        int a = s.charAt(i) - '0';
        int b = s.charAt(i + 1) - '0';
        if (a < 0 || a > 9 || b < 0 || b > 9) throw new IllegalArgumentException("Invalid number in: " + s);
        return a * 10 + b;
    }

    private static int parse4Digits(String s, int i) {
        int n = 0;
        for (int k = 0; k < 4; k++) {
            int c = s.charAt(i + k) - '0';
            if (c < 0 || c > 9) throw new IllegalArgumentException("Invalid number in: " + s);
            n = n * 10 + c;
        }
        return n;
    }

    private static void validateDate(DateParts p) {
        if (p.y < 1) throw new IllegalArgumentException("Year must be >= 1");
        if (p.m < 1 || p.m > 12) throw new IllegalArgumentException("Month must be between 1 and 12");
        int maxDay = daysInMonth(p.m, p.y);
        if (p.d < 1 || p.d > maxDay) throw new IllegalArgumentException("Day must be 1.."+maxDay);
    }

    private static int daysInMonth(int m, int y) {
        switch (m) {
            case 1: return 31;
            case 2: return isLeapYear(y) ? 29 : 28;
            case 3: return 31;
            case 4: return 30;
            case 5: return 31;
            case 6: return 30;
            case 7: return 31;
            case 8: return 31;
            case 9: return 30;
            case 10: return 31;
            case 11: return 30;
            case 12: return 31;
            default: throw new IllegalArgumentException("Invalid month");
        }
    }

    private static boolean isLeapYear(int y) {
        return (y % 4 == 0) && (y % 100 != 0 || y % 400 == 0);
    }

    private static String pad2(int n) { return (n < 10 ? "0" : "") + n; }
    private static String pad4(int n) {
        if (n >= 1000) return String.valueOf(n);
        if (n >= 100) return "0" + n;
        if (n >= 10) return "00" + n;
        return "000" + n;
    }
    public static int toSerialDay(DateParts p) {
        int y = p.y;

        int daysBeforeYear = 365 * (y - 1);
        daysBeforeYear += (y - 1) / 4;
        daysBeforeYear -= (y - 1) / 100;
        daysBeforeYear += (y - 1) / 400;

        int[] daysBeforeMonthNonLeap = {0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334};
        int daysBeforeMonth = daysBeforeMonthNonLeap[p.m - 1];

        if (p.m > 2 && isLeapYear(y)) {
            daysBeforeMonth += 1;
        }

        return daysBeforeYear + daysBeforeMonth + p.d;
    }
}