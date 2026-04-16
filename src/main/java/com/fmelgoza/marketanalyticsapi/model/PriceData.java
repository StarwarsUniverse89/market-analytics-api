package com.fmelgoza.marketanalyticsapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class PriceData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Symbol is required")
    private String symbol;

    @NotNull(message = "Date is required")
    private LocalDate tradingDate;

    @NotNull(message = "Open price is required")
    private BigDecimal openPrice;

    @NotNull(message = "Close price is required")
    private BigDecimal closePrice;

    @NotNull(message = "High price is required")
    private BigDecimal highPrice;

    @NotNull(message = "Low price is required")
    private BigDecimal lowPrice;

    @NotNull(message = "Volume is required")
    private Long volume;

    public PriceData() {
    }

    public PriceData(Long id, String symbol, LocalDate tradingDate, BigDecimal openPrice,
                     BigDecimal closePrice, BigDecimal highPrice, BigDecimal lowPrice, Long volume) {
        this.id = id;
        this.symbol = symbol;
        this.tradingDate = tradingDate;
        this.openPrice = openPrice;
        this.closePrice = closePrice;
        this.highPrice = highPrice;
        this.lowPrice = lowPrice;
        this.volume = volume;
    }

    public Long getId() {
        return id;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public LocalDate getTradingDate() {
        return tradingDate;
    }

    public void setTradingDate(LocalDate tradingDate) {
        this.tradingDate = tradingDate;
    }

    public BigDecimal getOpenPrice() {
        return openPrice;
    }

    public void setOpenPrice(BigDecimal openPrice) {
        this.openPrice = openPrice;
    }

    public BigDecimal getClosePrice() {
        return closePrice;
    }

    public void setClosePrice(BigDecimal closePrice) {
        this.closePrice = closePrice;
    }

    public BigDecimal getHighPrice() {
        return highPrice;
    }

    public void setHighPrice(BigDecimal highPrice) {
        this.highPrice = highPrice;
    }

    public BigDecimal getLowPrice() {
        return lowPrice;
    }

    public void setLowPrice(BigDecimal lowPrice) {
        this.lowPrice = lowPrice;
    }

    public Long getVolume() {
        return volume;
    }

    public void setVolume(Long volume) {
        this.volume = volume;
    }
}