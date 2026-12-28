package com.danielkolocka.insidersignal.price;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;

@Component
public class FinnhubPriceProvider implements PriceProvider {

    private final RestClient restClient;

    public FinnhubPriceProvider(RestClient.Builder builder,
                                @Value("${finnhub.api-key}") String apiKey) {
        this.restClient = builder
                .baseUrl("https://finnhub.io/api/v1")
                .defaultHeader("X-Finnhub-Token", apiKey)
                .build();
    }

    @Override
    public BigDecimal getPrice(String ticker) {
        FinnhubQuote quote = restClient.get()
//                .uri(uriBuilder -> uriBuilder
//                        .path("/quote")
//                        .queryParam("symbol", ticker)
//                        .build())
                .uri("/quote?symbol={ticker}", ticker)
                .retrieve()
                .body(FinnhubQuote.class);

        // Finnhub answers unknown tickers with 200 and a price of 0
        if (quote == null || quote.currentPrice() == null
                || quote.currentPrice().signum() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No price found for: " + ticker);
        }
        return quote.currentPrice();
    }
}
