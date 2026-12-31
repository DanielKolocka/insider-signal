package com.danielkolocka.insidersignal.dto;

import java.math.BigDecimal;

public record PortfolioHoldingResponse(
        HoldingResponse holding,
        BigDecimal portfolio_percentage
) {}
