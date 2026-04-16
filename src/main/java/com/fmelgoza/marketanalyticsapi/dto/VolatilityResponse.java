package com.fmelgoza.marketanalyticsapi.dto;

import java.math.BigDecimal;

public class VolatilityResponse {
    private String symbol;
    private int period;
    private BigDecimal volatility;

    public VolatilityResponse(String symbol, int period, BigDecimal volatility) {
        this.symbol = symbol;
        this.period = period;
        this.volatility = volatility;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getPeriod() {
        return period;
    }

    public BigDecimal getVolatility() {
        return volatility;
    }
}