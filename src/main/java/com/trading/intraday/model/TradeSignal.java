package com.trading.intraday.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data                       // generates getters, setters, equals, hashCode, toString
@NoArgsConstructor          // no-args constructor
@AllArgsConstructor         // all-args constructor
public class TradeSignal {

    public enum SignalType {
        BUY, SELL, HOLD
    }

    private String symbol;                // stock/asset symbol
    private SignalType type;              // BUY / SELL / HOLD
    private double entryPrice;            // Suggested entry price
    private double stopLoss;              // Risk management
    private double targetPrice;           // Profit target
    private LocalDateTime generatedAt;    // Time when signal was generated
    private String strategy;              // e.g., "Moving Average Crossover"

    // Utility Methods
    public boolean isProfitable(double currentPrice) {
        return (type == SignalType.BUY && currentPrice >= targetPrice)
                || (type == SignalType.SELL && currentPrice <= targetPrice);
    }

    public boolean isStopLossHit(double currentPrice) {
        return (type == SignalType.BUY && currentPrice <= stopLoss)
                || (type == SignalType.SELL && currentPrice >= stopLoss);
    }

    public String getAction() {
        return type.name(); // returns "BUY" / "SELL" / "HOLD"
    }
}
