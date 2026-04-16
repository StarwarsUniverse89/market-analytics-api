package com.fmelgoza.marketanalyticsapi.service;

import com.fmelgoza.marketanalyticsapi.dto.SmaResponse;
import com.fmelgoza.marketanalyticsapi.exception.ResourceNotFoundException;
import com.fmelgoza.marketanalyticsapi.model.PriceData;
import com.fmelgoza.marketanalyticsapi.repository.PriceDataRepository;
import com.fmelgoza.marketanalyticsapi.dto.VolatilityResponse;
import com.fmelgoza.marketanalyticsapi.dto.RsiResponse;
import com.fmelgoza.marketanalyticsapi.dto.SummaryResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class PriceDataService {

    private final PriceDataRepository priceDataRepository;

    public PriceDataService(PriceDataRepository priceDataRepository) {
        this.priceDataRepository = priceDataRepository;
    }

    public PriceData createPriceData(PriceData priceData) {
        priceData.setSymbol(priceData.getSymbol().toUpperCase());
        return priceDataRepository.save(priceData);
    }

    public List<PriceData> getPriceHistory(String symbol) {
        return priceDataRepository.findBySymbolOrderByTradingDateDesc(symbol.toUpperCase());
    }

    public SmaResponse calculateSma(String symbol, int period) {
        List<PriceData> priceHistory =
                priceDataRepository.findBySymbolOrderByTradingDateDesc(symbol.toUpperCase());

        if (priceHistory.isEmpty()) {
            throw new ResourceNotFoundException("No price history found for symbol " + symbol);
        }

        if (priceHistory.size() < period) {
            throw new IllegalArgumentException(
                    "Not enough price data to calculate SMA for period " + period
            );
        }

        BigDecimal sum = BigDecimal.ZERO;

        for (int i = 0; i < period; i++) {
            sum = sum.add(priceHistory.get(i).getClosePrice());
        }

        BigDecimal sma = sum.divide(BigDecimal.valueOf(period), 2, RoundingMode.HALF_UP);

        return new SmaResponse(symbol.toUpperCase(), period, sma);
    }
    public RsiResponse calculateRsi(String symbol, int period) {
        List<PriceData> priceHistory =
                priceDataRepository.findBySymbolOrderByTradingDateDesc(symbol.toUpperCase());

        if (priceHistory.isEmpty()) {
            throw new ResourceNotFoundException("No price history found for symbol " + symbol);
        }

        if (priceHistory.size() < period + 1) {
            throw new IllegalArgumentException("Not enough price data to calculate RSI for period " + period);
        }

        double totalGain = 0.0;
        double totalLoss = 0.0;

        for (int i = 0; i < period; i++) {
            BigDecimal currentClose = priceHistory.get(i).getClosePrice();
            BigDecimal previousClose = priceHistory.get(i + 1).getClosePrice();

            double change = currentClose.subtract(previousClose).doubleValue();

            if (change > 0) {
                totalGain += change;
            } else {
                totalLoss += Math.abs(change);
            }
        }

        double averageGain = totalGain / period;
        double averageLoss = totalLoss / period;

        double rsiValue;

        if (averageLoss == 0) {
            rsiValue = 100.0;
        } else {
            double rs = averageGain / averageLoss;
            rsiValue = 100 - (100 / (1 + rs));
        }

        BigDecimal rsi = BigDecimal.valueOf(rsiValue).setScale(2, RoundingMode.HALF_UP);

        return new RsiResponse(symbol.toUpperCase(), period, rsi);
    }

    public VolatilityResponse calculateVolatility(String symbol, int period) {
        List<PriceData> priceHistory =
                priceDataRepository.findBySymbolOrderByTradingDateDesc(symbol.toUpperCase());

        if (priceHistory.isEmpty()) {
            throw new ResourceNotFoundException("No price history found for symbol " + symbol);
        }

        if (priceHistory.size() < period + 1) {
            throw new IllegalArgumentException("Not enough price data to calculate volatility for period " + period);
        }

        double[] returns = new double[period];

        for (int i = 0; i < period; i++) {
            BigDecimal currentClose = priceHistory.get(i).getClosePrice();
            BigDecimal previousClose = priceHistory.get(i + 1).getClosePrice();

            double dailyReturn = currentClose.subtract(previousClose)
                    .divide(previousClose, 8, RoundingMode.HALF_UP)
                    .doubleValue();

            returns[i] = dailyReturn;
        }

        double mean = 0.0;
        for (double r : returns) {
            mean += r;
        }
        mean = mean / period;

        double variance = 0.0;
        for (double r : returns) {
            variance += Math.pow(r - mean, 2);
        }
        variance = variance / period;

        double stdDev = Math.sqrt(variance);

        BigDecimal volatility = BigDecimal.valueOf(stdDev).setScale(6, RoundingMode.HALF_UP);

        return new VolatilityResponse(symbol.toUpperCase(), period, volatility);
    }

    public SummaryResponse getSummary(String symbol, int period) {

        SmaResponse sma = calculateSma(symbol, period);
        VolatilityResponse vol = calculateVolatility(symbol, period);
        RsiResponse rsi = calculateRsi(symbol, period);

        return new SummaryResponse(
                symbol.toUpperCase(),
                period,
                sma.getSma(),
                vol.getVolatility(),
                rsi.getRsi()
        );
    }
}