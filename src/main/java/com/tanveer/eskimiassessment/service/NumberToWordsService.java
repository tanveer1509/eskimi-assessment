package com.tanveer.eskimiassessment.service;

import org.springframework.stereotype.Service;

@Service
public class NumberToWordsService {

    private static final String[] ONES = {
            "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"
    };

    private static final String[] TEENS = {
            "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"
    };

    private static final String[] TENS = {
            "", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"
    };

    public String convert(String input) {

        String[] parts = input.split("\\.");
        int whole = Integer.parseInt(parts[0]);

        StringBuilder out = new StringBuilder();
        out.append(toWords0to999(whole));

        if (parts.length == 2) {
            out.append(" point ");
            String frac = parts[1];
            for (int i = 0; i < frac.length(); i++) {
                int digit = frac.charAt(i) - '0';
                out.append(ONES[digit]);
                if (i != frac.length() - 1) out.append(" ");
            }
        }
        return out.toString().trim();
    }

    private String toWords0to999(int n) {
        if (n < 10) return ONES[n];
        if (n < 20) return TEENS[n - 10];
        if (n < 100) return twoDigits(n);

        int hundreds = n / 100;
        int rem = n % 100;

        if (rem == 0) return ONES[hundreds] + " hundred";
        return ONES[hundreds] + " hundred " + toWords0to999(rem);
    }

    private String twoDigits(int n) {
        int t = n / 10;
        int o = n % 10;

        if (o == 0) return TENS[t];
        return TENS[t] + " " + ONES[o];
    }
}
