package com.example.currencytracker.service;

import com.example.currencytracker.dto.NbuExchangeRateResponseDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Arrays;

@Service
public class NbuCurrencyService {

    private final RestTemplate restTemplate;
    private static final String NBU_API_URL = "https://bank.gov.ua/NBUStatService/v1/statdirectory/exchange?json";
    private static final List<String> TRACKED_CURRENCIES = Arrays.asList("USD", "EUR", "PLN", "GBP");

    public NbuCurrencyService() {
        this.restTemplate = new RestTemplate();
    }

    public List<NbuExchangeRateResponseDto> fetchCurrentRates() {
        ResponseEntity<List<NbuExchangeRateResponseDto>> response = restTemplate.exchange(
                NBU_API_URL,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<NbuExchangeRateResponseDto>>() {}
        );
        
        List<NbuExchangeRateResponseDto> allRates = response.getBody();
        if (allRates == null) return List.of();
        
        return allRates.stream()
                .filter(rate -> TRACKED_CURRENCIES.contains(rate.getCurrencyCode()))
                .collect(Collectors.toList());
    }
}
