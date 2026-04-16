package com.fmelgoza.marketanalyticsapi.controller;

import com.fmelgoza.marketanalyticsapi.model.PriceData;
import com.fmelgoza.marketanalyticsapi.service.PriceDataService;
import jakarta.validation.Valid;
import com.fmelgoza.marketanalyticsapi.dto.SummaryResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prices")
public class PriceDataController {

    private final PriceDataService priceDataService;

    public PriceDataController(PriceDataService priceDataService) {
        this.priceDataService = priceDataService;
    }

    @PostMapping
    public PriceData createPriceData(@Valid @RequestBody PriceData priceData) {
        return priceDataService.createPriceData(priceData);
    }

    @GetMapping("/{symbol}")
    public List<PriceData> getPriceHistory(@PathVariable String symbol) {
        return priceDataService.getPriceHistory(symbol);
    }

    @GetMapping("/{symbol}/summary")
    public SummaryResponse getSummary(@PathVariable String symbol, @RequestParam int period) {
        return priceDataService.getSummary(symbol, period);
    }
}