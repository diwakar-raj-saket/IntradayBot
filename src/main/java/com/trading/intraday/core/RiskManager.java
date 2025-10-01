package com.trading.intraday.core;

import com.trading.intraday.model.TradeSignal;

public class RiskManager {

    private final double maxRiskPerTrade;  // % of capital
    private final double capital;

    public RiskManager(double capital, double maxRiskPerTrade) {
        this.capital = capital;
        this.maxRiskPerTrade = maxRiskPerTrade;
    }

    public int calculatePositionSize(double price) {
        double riskCapital = capital * maxRiskPerTrade;
        return (int) (riskCapital / price);
    }

    public boolean validateSignal(TradeSignal signal) {
        // Example: filter out HOLD
        return !signal.getAction().equals("HOLD");
    }
}
