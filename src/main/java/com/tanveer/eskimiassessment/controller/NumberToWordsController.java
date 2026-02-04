package com.tanveer.eskimiassessment.controller;

import com.tanveer.eskimiassessment.dto.NumberToWordsRequest;
import com.tanveer.eskimiassessment.dto.NumberToWordsResponse;
import com.tanveer.eskimiassessment.service.NumberToWordsService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/number-to-words")
public class NumberToWordsController {

    private final NumberToWordsService numberToWordsService;

    public NumberToWordsController(NumberToWordsService numberToWordsService) {
        this.numberToWordsService = numberToWordsService;
    }

    @PostMapping
    public NumberToWordsResponse convert(@Valid @RequestBody NumberToWordsRequest request) {
        String words = numberToWordsService.convert(request.getNumber());
        return new NumberToWordsResponse(words);
    }
}