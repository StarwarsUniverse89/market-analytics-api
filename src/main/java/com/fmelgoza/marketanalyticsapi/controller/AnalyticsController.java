package com.fmelgoza.marketanalyticsapi.controller;

import com.fmelgoza.marketanalyticsapi.dto.RsiResponse;
import com.fmelgoza.marketanalyticsapi.dto.SmaResponse;
import com.fmelgoza.marketanalyticsapi.dto.SummaryResponse;
import com.fmelgoza.marketanalyticsapi.dto.VolatilityResponse;
import com.fmelgoza.marketanalyticsapi.service.PriceDataService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    private final PriceDataService priceDataService;

    public AnalyticsController(PriceDataService priceDataService) {
        this.priceDataService = priceDataService;
    }

    @GetMapping("/{symbol}/sma")
    public SmaResponse getSma(@PathVariable String symbol, @RequestParam int period) {
        return priceDataService.calculateSma(symbol, period);
    }

    @GetMapping("/{symbol}/volatility")
    public VolatilityResponse getVolatility(@PathVariable String symbol, @RequestParam int period) {
        return priceDataService.calculateVolatility(symbol, period);
    }

    @GetMapping("/{symbol}/rsi")
    public RsiResponse getRsi(@PathVariable String symbol, @RequestParam int period) {
        return priceDataService.calculateRsi(symbol, period);
    }

    @GetMapping("/{symbol}/summary")
    public SummaryResponse getSummary(@PathVariable String symbol, @RequestParam int period) {
        return priceDataService.getSummary(symbol, period);
    }
}