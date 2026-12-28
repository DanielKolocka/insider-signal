package com.danielkolocka.insidersignal.dto;

import java.math.BigDecimal;

public record HoldingResponse(
        String ticker,
        BigDecimal shares,
        BigDecimal avg_cost,
        BigDecimal price,
        BigDecimal market_value,
        BigDecimal cost_basis,
        BigDecimal pnl,
        BigDecimal pnl_percentage
) {}
