package com.example.currencytracker.service;

import com.example.currencytracker.entity.ExchangeRate;
import com.example.currencytracker.entity.Portfolio;
import com.example.currencytracker.dto.NbuExchangeRateResponseDto;
import com.example.currencytracker.repository.PortfolioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PortfolioService {

    private final PortfolioRepository portfolioRepository;
    private final NbuCurrencyService nbuCurrencyService;

    public PortfolioService(PortfolioRepository portfolioRepository, NbuCurrencyService nbuCurrencyService) {
        this.portfolioRepository = portfolioRepository;
        this.nbuCurrencyService = nbuCurrencyService;
    }

    public List<Portfolio> getAllPortfolios() {
        return portfolioRepository.findAll();
    }

    public Portfolio getPortfolioById(Long id) {
        return portfolioRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid portfolio Id:" + id));
    }

    public void createPortfolio(Portfolio portfolio) {
        portfolioRepository.save(portfolio);
    }

    public Portfolio updatePortfolio(Long id, Portfolio newPortfolioData) {
        Portfolio existing = getPortfolioById(id);
        existing.setName(newPortfolioData.getName());
        existing.setDescription(newPortfolioData.getDescription());
        existing.setOwnerName(newPortfolioData.getOwnerName());
        return portfolioRepository.save(existing);
    }

    public void deletePortfolio(Long id) {
        portfolioRepository.deleteById(id);
    }

    @Transactional
    public void syncRatesForPortfolio(Long portfolioId) {
        Portfolio portfolio = getPortfolioById(portfolioId);
        
        List<NbuExchangeRateResponseDto> currentRates = nbuCurrencyService.fetchCurrentRates();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        // Clear existing to replace with latest
        portfolio.getExchangeRates().clear();

        for (NbuExchangeRateResponseDto rateDto : currentRates) {
            ExchangeRate rate = ExchangeRate.builder()
                    .currencyCode(rateDto.getCurrencyCode())
                    .currencyName(rateDto.getCurrencyName())
                    .rate(BigDecimal.valueOf(rateDto.getRate()))
                    .exchangeDate(LocalDate.parse(rateDto.getExchangeDate(), formatter))
                    .portfolio(portfolio)
                    .build();
            portfolio.getExchangeRates().add(rate);
        }
        
        portfolioRepository.save(portfolio);
    }
}
