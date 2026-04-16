package com.fmelgoza.marketanalyticsapi.dto;

import java.math.BigDecimal;

public class SummaryResponse {

    private String symbol;
    private int period;
    private BigDecimal sma;
    private BigDecimal volatility;
    private BigDecimal rsi;

    public SummaryResponse(String symbol, int period,
                           BigDecimal sma,
                           BigDecimal volatility,
                           BigDecimal rsi) {
        this.symbol = symbol;
        this.period = period;
        this.sma = sma;
        this.volatility = volatility;
        this.rsi = rsi;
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

    public BigDecimal getVolatility() {
        return volatility;
    }

    public BigDecimal getRsi() {
        return rsi;
    }
}