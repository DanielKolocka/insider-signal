package com.danielkolocka.insidersignal.price;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.math.BigDecimal;
import java.util.Optional;

@Component
public class FinnhubPriceProvider implements PriceProvider {

    private static final Logger log = LoggerFactory.getLogger(FinnhubPriceProvider.class);

    private final RestClient restClient;

    public FinnhubPriceProvider(RestClient.Builder builder,
                                @Value("${finnhub.api-key}") String apiKey) {
        this.restClient = builder
                .baseUrl("https://finnhub.io/api/v1")
                .defaultHeader("X-Finnhub-Token", apiKey)
                .build();
    }

    @Override
    public Optional<BigDecimal> getPrice(String ticker) {
        FinnhubQuote quote;
        try {
            quote = restClient.get()
//                .uri(uriBuilder -> uriBuilder
//                        .path("/quote")
//                        .queryParam("symbol", ticker)
//                        .build())
                    .uri("/quote?symbol={ticker}", ticker)
                    .retrieve()
                    .body(FinnhubQuote.class);
        } catch (RestClientException e) {
            // Timeouts, connection failures and error responses (4xx/5xx)
            log.warn("Could not fetch price for {}: {}", ticker, e.getMessage());
            return Optional.empty();
        }

        // Finnhub answers unknown tickers with 200 and a price of 0
        if (quote == null || quote.currentPrice() == null
                || quote.currentPrice().signum() == 0) {
            return Optional.empty();
        }
        return Optional.of(quote.currentPrice());
    }
}
