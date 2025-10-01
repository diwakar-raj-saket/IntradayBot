package com.trading.intraday.core;


import com.trading.intraday.model.Candle;
import com.trading.intraday.model.OrderRequest;
import com.trading.intraday.model.TradeSignal;
import com.trading.intraday.service.OrderService;
import com.trading.intraday.strategy.RsiVwapStrategy;

import java.util.Deque;

public class TradeEngine {

    private final RiskManager riskManager;
    private final boolean paperTrading;
    private final OrderService orderService;
    private final RsiVwapStrategy rsiVwapStrategy;

    public TradeEngine(RiskManager riskManager, boolean paperTrading, OrderService orderService, RsiVwapStrategy rsiVwapStrategy ) {
        this.riskManager = riskManager;
        this.paperTrading = paperTrading;
        this.orderService = orderService;
        this.rsiVwapStrategy = rsiVwapStrategy;
    }

    public void execute(TradeSignal signal) {
        if (!riskManager.validateSignal(signal)) {
            System.out.println("No trade taken. " + signal.getStrategy());
            return;
        }

        int qty = riskManager.calculatePositionSize(signal.getEntryPrice());
        if (paperTrading) {
            System.out.println("[PAPER TRADE] " + signal.getAction() +
                    " " + qty + " @ " + signal.getEntryPrice() +
                    " Reason: " + signal.getStrategy());
        } else {
            // TODO: Hook Zerodha KiteConnect order placement
            System.out.println("[LIVE TRADE] " + signal.getAction() +
                    " " + qty + " @ " + signal.getEntryPrice() +
                    " Reason: " + signal.getStrategy());
        }
    }
    public void runStrategy(Deque<Candle> candles, String symbol) {
        // 1. Generate signal from strategy
        TradeSignal signal = rsiVwapStrategy.generateSignal(candles);

        // 2. Validate via RiskManager
        if (signal != null && riskManager.validateSignal(signal)) {
            // 3. Convert TradeSignal -> OrderRequest
            OrderRequest order = new OrderRequest(symbol, signal.getAction(), signal.getQuantity());

            // 4. Place order
            orderService.placeOrder(order);
        }
    }

}

