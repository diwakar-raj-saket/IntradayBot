package com.trading.intraday.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "bot")
public class BotProperties {
    private String apiKey;
    private String apiSecret;
    private String tokenFile;
    private boolean paperTrading;
    private List<String> instruments;
    private double capitalPerTrade;
    private int maxOpenPositions;
    private Market market = new Market();

    @Getter
    @Setter
    public static class Market {
        private String tz;
        private String open;
        private String close;
    }
}
