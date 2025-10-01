package com.trading.intraday.strategy;

import com.trading.intraday.model.Candle;
import com.trading.intraday.model.TradeSignal;

public interface Strategy {
    TradeSignal generateSignal(Candle data);
}