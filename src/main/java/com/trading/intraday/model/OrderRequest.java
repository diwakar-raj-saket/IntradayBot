package com.trading.intraday.model;

public class OrderRequest {
    public final String tradingsymbol; // e.g. "SBIN"
    public final String exchange; // e.g. "NSE"
    public final String transactionType; // BUY / SELL
    public final int quantity;
    public final String product; // MIS for intraday
    public final String orderType; // MARKET / LIMIT
    public final Double price; // null if MARKET
    public final Double stoploss; // optional
    public final Double target; // optional


    public OrderRequest(String tradingsymbol, String exchange, String transactionType,
                        int quantity, String product, String orderType,
                        Double price, Double stoploss, Double target) {
        this.tradingsymbol = tradingsymbol; this.exchange = exchange;
        this.transactionType = transactionType; this.quantity = quantity;
        this.product = product; this.orderType = orderType;
        this.price = price; this.stoploss = stoploss; this.target = target;
    }
}
