package com.trading.intraday.service;

import com.trading.intraday.model.OrderRequest;

@Service
public class OrderService {
    private final ZerodhaClient zerodhaClient;

    public OrderService(ZerodhaClient zerodhaClient) {
        this.zerodhaClient = zerodhaClient;
    }

    public void placeOrder(OrderRequest request) {
        zerodhaClient.placeOrder(request);
    }
}
