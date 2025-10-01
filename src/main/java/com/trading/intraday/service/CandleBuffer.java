package com.trading.intraday.service;

import com.trading.intraday.model.Candle;
import org.springframework.stereotype.Component;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

@Component
public class CandleBuffer {
    private final Deque<Candle> buffer = new ArrayDeque<>();
    private final int maxSize = 100;

    public void addCandle(Candle candle) {
        buffer.addLast(candle);
        if (buffer.size() > maxSize) {
            buffer.removeFirst();
        }
    }

    public List<Candle> getCandles() {
        return new ArrayList<>(buffer);
    }

    public boolean isReady() {
        return buffer.size() >= maxSize;
    }
}

