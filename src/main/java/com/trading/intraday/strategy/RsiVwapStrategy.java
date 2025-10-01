package com.trading.intraday.strategy;


import com.trading.intraday.model.Candle;
import com.trading.intraday.model.TradeSignal;

import java.util.Deque;
import java.util.List;

public class RsiVwapStrategy implements Strategy {

    private final int rsiPeriod;

    public RsiVwapStrategy(int rsiPeriod) {
        this.rsiPeriod = rsiPeriod;
    }

    @Override
    public TradeSignal generateSignal(Deque<Candle> candles) {
        List<Double> closes = candles.getClose();
        List<Double> volumes = candles.getVolume();

        double rsi = Indicators.rsi(closes, rsiPeriod);
        double vwap = Indicators.vwap(closes, volumes);
        double lastPrice = closes.get(closes.size() - 1);

        if (rsi < 30 && lastPrice < vwap) {
            return new TradeSignal("BUY", lastPrice, "RSI < 30 & price < VWAP");
        } else if (rsi > 70 && lastPrice > vwap) {
            return new TradeSignal("SELL", lastPrice, "RSI > 70 & price > VWAP");
        }
        return new TradeSignal("HOLD", lastPrice, "No signal");
    }
}

