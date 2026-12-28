package com.danielkolocka.insidersignal.price;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public record FinnhubQuote(
        @JsonProperty("c") BigDecimal currentPrice
) {
}
