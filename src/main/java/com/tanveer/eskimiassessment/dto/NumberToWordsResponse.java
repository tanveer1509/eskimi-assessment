package com.tanveer.eskimiassessment.dto;

public class NumberToWordsResponse {
    private String words;

    public NumberToWordsResponse() {}

    public NumberToWordsResponse (String words) {
        this.words = words;
    }

    public String getWords() {
        return words;
    }
    public void setWords(String words) { this.words = words; }
}
