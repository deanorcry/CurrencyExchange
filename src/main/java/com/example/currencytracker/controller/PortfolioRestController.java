package com.example.currencytracker.controller;

import com.example.currencytracker.entity.Portfolio;
import com.example.currencytracker.service.PortfolioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/portfolios")
public class PortfolioRestController {

    private final PortfolioService portfolioService;

    public PortfolioRestController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping
    public List<Portfolio> getAll() {
        return portfolioService.getAllPortfolios();
    }

    @PostMapping
    public Portfolio create(@RequestBody Portfolio portfolio) {
        portfolioService.createPortfolio(portfolio);
        return portfolio;
    }

    @GetMapping("/{id}")
    public Portfolio getById(@PathVariable("id") Long id) {
        return portfolioService.getPortfolioById(id);
    }

    @PutMapping("/{id}")
    public Portfolio update(@PathVariable("id") Long id, @RequestBody Portfolio portfolio) {
        return portfolioService.updatePortfolio(id, portfolio);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        portfolioService.deletePortfolio(id);
        return ResponseEntity.noContent().build();
    }
}
