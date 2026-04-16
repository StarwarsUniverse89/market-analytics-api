package com.fmelgoza.marketanalyticsapi.controller;

import com.fmelgoza.marketanalyticsapi.model.Ticker;
import com.fmelgoza.marketanalyticsapi.service.TickerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickers")
public class TickerController {

    private final TickerService tickerService;

    public TickerController(TickerService tickerService) {
        this.tickerService = tickerService;
    }

    @GetMapping
    public List<Ticker> getAllTickers() {
        return tickerService.getAllTickers();
    }

    @GetMapping("/{symbol}")
    public Ticker getTickerBySymbol(@PathVariable String symbol) {
        return tickerService.getTickerBySymbol(symbol.toUpperCase());
    }

    @PostMapping
    public Ticker createTicker(@Valid @RequestBody Ticker ticker) {
        return tickerService.createTicker(ticker);
    }

    @DeleteMapping("/{symbol}")
    public String deleteTicker(@PathVariable String symbol) {
        tickerService.deleteTicker(symbol);
        return "Ticker deleted";
    }
}