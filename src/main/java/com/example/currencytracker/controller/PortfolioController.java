package com.example.currencytracker.controller;

import com.example.currencytracker.entity.Portfolio;
import com.example.currencytracker.service.PortfolioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class PortfolioController {

    private final PortfolioService portfolioService;

    public PortfolioController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("portfolios", portfolioService.getAllPortfolios());
        model.addAttribute("newPortfolio", new Portfolio());
        return "index";
    }

    @PostMapping("/portfolio")
    public String createPortfolio(@ModelAttribute Portfolio portfolio) {
        portfolioService.createPortfolio(portfolio);
        return "redirect:/";
    }

    @GetMapping("/portfolio/{id}")
    public String viewPortfolio(@PathVariable("id") Long id, Model model) {
        Portfolio portfolio = portfolioService.getPortfolioById(id);
        model.addAttribute("portfolio", portfolio);
        return "portfolio";
    }

    @PostMapping("/portfolio/{id}/delete")
    public String deletePortfolio(@PathVariable("id") Long id) {
        portfolioService.deletePortfolio(id);
        return "redirect:/";
    }

    @PostMapping("/portfolio/{id}/sync")
    public String syncPortfolio(@PathVariable("id") Long id) {
        portfolioService.syncRatesForPortfolio(id);
        return "redirect:/portfolio/" + id;
    }
}
