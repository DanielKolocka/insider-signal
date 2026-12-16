package com.danielkolocka.insidersignal.dto;

import java.math.BigDecimal;

public record HoldingResponse(String ticker, BigDecimal shares) {}