package com.trading.intraday.scheduler;

import com.trading.intraday.core.TradeEngine;
import com.trading.intraday.service.CandleBuffer;
import com.trading.intraday.service.MarketDataService;
import jakarta.annotation.PostConstruct;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MarketScheduler {

    private final MarketDataService marketDataService;
    private final CandleBuffer candleBuffer;
    private final TradeEngine tradeEngine;

    private final String SYMBOL = "RELIANCE";  // example

    public MarketScheduler(MarketDataService marketDataService,
                           CandleBuffer candleBuffer,
                           TradeEngine tradeEngine) {
        this.marketDataService = marketDataService;
        this.candleBuffer = candleBuffer;
        this.tradeEngine = tradeEngine;
    }

    // Preload last 100 mins on startup
    @PostConstruct
    public void init() {
        marketDataService.preloadHistory(SYMBOL, 100);
    }

    // Run every 1 min
    @Scheduled(fixedRate = 60000)   // 60000 ms = 1 min
    public void runCycle() {
        // 1. Fetch latest candle
        marketDataService.fetchLatest(SYMBOL);

        // 2. Run strategy only if buffer ready
        if (candleBuffer.isReady()) {
            tradeEngine.runStrategy(candleBuffer.getCandles(), SYMBOL);
        }
    }
}

