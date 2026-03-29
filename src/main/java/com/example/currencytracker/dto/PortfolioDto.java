package com.example.currencytracker.dto;

import lombok.Data;
import java.util.List;

@Data
public class PortfolioDto {
    private Long id;
    private String name;
    private String description;
    private String ownerName;
    private List<ExchangeRateDto> exchangeRates;
}
