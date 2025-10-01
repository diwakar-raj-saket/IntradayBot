package com.trading.intraday.strategy;

import com.trading.intraday.model.Candle;

import java.util.*;


public class Indicators {
    public static double[] sma(List<Candle> candles, int period) {
        double[] out = new double[candles.size()];
        double sum = 0;
        Deque<Double> q = new ArrayDeque<>();
        for (int i = 0; i < candles.size(); i++) {
            double c = candles.get(i).getClose();
            sum += c;
            q.addLast(c);
            if (q.size() > period) {
                sum -= q.removeFirst();
            }
            out[i] = q.size() == period ? sum / period : Double.NaN;
        }
        return out;
    }

    public static double[] rsi(List<Candle> candles, int period) {
        double[] out = new double[candles.size()];
        double avgGain = 0, avgLoss = 0;
        boolean seeded = false;
        for (int i = 1; i < candles.size(); i++) {
            double ch = candles.get(i).getClose() - candles.get(i - 1).getClose();
            double gain = Math.max(ch, 0), loss = Math.max(-ch, 0);
            if (i <= period) {
                avgGain += gain;
                avgLoss += loss;
                if (i == period) {
                    avgGain /= period;
                    avgLoss /= period;
                    seeded = true;
                }
            } else {
                avgGain = (avgGain * (period - 1) + gain) / period;
                avgLoss = (avgLoss * (period - 1) + loss) / period;
            }
            if (seeded) {
                double rs = avgLoss == 0 ? 100 : avgGain / avgLoss;
                out[i] = 100 - (100 / (1 + rs));
            } else out[i] = Double.NaN;
        }
        return out;
    }

    public static double vwap(List<Double> closes, List<Double> volumes) {
        double pv = 0, vol = 0;
        for (int i = 0; i < closes.size(); i++) {
            pv += closes.get(i) * volumes.get(i);
            vol += volumes.get(i);
        }
        return vol == 0 ? closes.getLast() : pv / vol;
    }
}