package com.fmelgoza.marketanalyticsapi.service;

import com.fmelgoza.marketanalyticsapi.exception.ResourceNotFoundException;
import com.fmelgoza.marketanalyticsapi.model.Ticker;
import com.fmelgoza.marketanalyticsapi.repository.TickerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TickerService {

    private final TickerRepository tickerRepository;

    public TickerService(TickerRepository tickerRepository) {
        this.tickerRepository = tickerRepository;
    }

    public List<Ticker> getAllTickers() {
        return tickerRepository.findAll();
    }

    public Ticker getTickerBySymbol(String symbol) {
        return tickerRepository.findBySymbol(symbol)
                .orElseThrow(() -> new ResourceNotFoundException("Ticker not found with symbol " + symbol));
    }

    public Ticker createTicker(Ticker ticker) {
        ticker.setSymbol(ticker.getSymbol().toUpperCase());
        return tickerRepository.save(ticker);
    }

    public void deleteTicker(String symbol) {
        if (!tickerRepository.existsBySymbol(symbol.toUpperCase())) {
            throw new ResourceNotFoundException("Ticker not found with symbol " + symbol);
        }
        tickerRepository.deleteBySymbol(symbol.toUpperCase());
    }
}