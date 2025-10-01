package com.trading.intraday.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Candle {
    private String symbol;              // e.g., "AAPL", "RELIANCE"
    private double open;
    private double high;
    private double low;
    private double close;
    private long volume;
    private LocalDateTime timestamp;    // time of this data point

    // Utility Methods
    public double getPriceChange() {
        return close - open;
    }

    public double getPriceChangePercent() {
        return (close - open) / open * 100;
    }
}
