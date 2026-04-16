package com.fmelgoza.marketanalyticsapi.repository;

import com.fmelgoza.marketanalyticsapi.model.Ticker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TickerRepository extends JpaRepository<Ticker, Long> {
    Optional<Ticker> findBySymbol(String symbol);
    void deleteBySymbol(String symbol);
    boolean existsBySymbol(String symbol);
}