package com.danielkolocka.insidersignal.dto;

import java.math.BigDecimal;
import java.util.List;

public record PortfolioResponse(
        BigDecimal total_market_value,
        BigDecimal total_cost_basis,
        BigDecimal total_pnl,
        BigDecimal total_pnl_percentage,
        List<String> missing_prices,
        List<PortfolioHoldingResponse> holdings
) {}
