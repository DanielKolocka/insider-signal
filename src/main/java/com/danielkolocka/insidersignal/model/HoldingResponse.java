package com.danielkolocka.insidersignal.model;

import java.math.BigDecimal;

public record HoldingResponse(String ticker, BigDecimal shares) {
}
