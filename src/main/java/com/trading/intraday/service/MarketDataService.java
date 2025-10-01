package com.trading.intraday.service;

import com.trading.intraday.model.Candle;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarketDataService {
    private final ZerodhaClient zerodhaClient;
    private final CandleBuffer buffer;

    public MarketDataService(ZerodhaClient zerodhaClient, CandleBuffer buffer) {
        this.zerodhaClient = zerodhaClient;
        this.buffer = buffer;
    }

    public void preloadHistory(String symbol, int minutes) {
        List<Candle> pastCandles = zerodhaClient.getHistoricalData(symbol, minutes);
        pastCandles.forEach(buffer::addCandle);
    }

    public void fetchLatest(String symbol) {
        Candle latest = zerodhaClient.getLatestCandle(symbol);
        buffer.addCandle(latest);
    }
}

