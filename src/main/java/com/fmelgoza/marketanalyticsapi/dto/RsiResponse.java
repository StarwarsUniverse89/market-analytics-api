package com.fmelgoza.marketanalyticsapi.dto;

import java.math.BigDecimal;

public class RsiResponse {
    private String symbol;
    private int period;
    private BigDecimal rsi;

    public RsiResponse(String symbol, int period, BigDecimal rsi) {
        this.symbol = symbol;
        this.period = period;
        this.rsi = rsi;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getPeriod() {
        return period;
    }

    public BigDecimal getRsi() {
        return rsi;
    }
}