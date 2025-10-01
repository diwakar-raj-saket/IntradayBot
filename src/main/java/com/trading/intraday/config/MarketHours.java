package com.trading.intraday.config;

import com.trading.intraday.util.TimeUtil;
import org.springframework.stereotype.Component;
import java.time.ZonedDateTime;


@Component
public class MarketHours {
    private final BotProperties props;
    public MarketHours(BotProperties props) { this.props = props; }


    public boolean isMarketOpenNow() {
        ZonedDateTime now = TimeUtil.now(props.getMarket().getTz());
        return TimeUtil.isBetween(now, props.getMarket().getOpen(), props.getMarket().getClose());
    }
}