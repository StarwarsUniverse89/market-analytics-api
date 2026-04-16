package com.fmelgoza.marketanalyticsapi.dto;

import java.math.BigDecimal;

public class SmaResponse {
    private String symbol;
    private int period;
    private BigDecimal sma;

    public SmaResponse(String symbol, int period, BigDecimal sma) {
        this.symbol = symbol;
        this.period = period;
        this.sma = sma;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getPeriod() {
        return period;
    }

    public BigDecimal getSma() {
        return sma;
    }
}