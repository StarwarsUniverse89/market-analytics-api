package com.fmelgoza.marketanalyticsapi.repository;

import com.fmelgoza.marketanalyticsapi.model.PriceData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PriceDataRepository extends JpaRepository<PriceData, Long> {
    List<PriceData> findBySymbolOrderByTradingDateDesc(String symbol);
}