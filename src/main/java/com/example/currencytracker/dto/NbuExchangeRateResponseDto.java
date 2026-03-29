package com.example.currencytracker.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class NbuExchangeRateResponseDto {
    @JsonProperty("r030")
    private Integer currencyCodeNum;
    
    @JsonProperty("txt")
    private String currencyName;
    
    @JsonProperty("rate")
    private Double rate;
    
    @JsonProperty("cc")
    private String currencyCode;
    
    @JsonProperty("exchangedate")
    private String exchangeDate;
}
