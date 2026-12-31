package com.danielkolocka.insidersignal.service;

import com.danielkolocka.insidersignal.dto.HoldingResponse;
import com.danielkolocka.insidersignal.dto.PortfolioHoldingResponse;
import com.danielkolocka.insidersignal.dto.PortfolioResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Service
public class PortfolioService {

    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);

    private final HoldingService holdingService;

    public PortfolioService(HoldingService holdingService) {
        this.holdingService = holdingService;
    }

    public PortfolioResponse getPortfolio() {
        List<HoldingResponse> holdings = holdingService.getAll();

        // Price is null when the price API is down or doesn't know the ticker
        List<HoldingResponse> pricedHoldings = new ArrayList<>();
        List<String> missingPrices = new ArrayList<>();
        for (HoldingResponse holding : holdings) {
            if (holding.price() == null) {
                missingPrices.add(holding.ticker());
            } else {
                pricedHoldings.add(holding);
            }
        }

        BigDecimal totalMarketValue = BigDecimal.ZERO;
        BigDecimal totalCostBasis = BigDecimal.ZERO;
        BigDecimal absoluteMarketValue = BigDecimal.ZERO;
        BigDecimal absoluteCostBasis = BigDecimal.ZERO;
        for (HoldingResponse holding : pricedHoldings) {
            totalMarketValue = totalMarketValue.add(holding.market_value());
            totalCostBasis = totalCostBasis.add(holding.cost_basis());
            // Shorts have negative values, so without abs they would cancel out longs
            absoluteMarketValue = absoluteMarketValue.add(holding.market_value().abs());
            absoluteCostBasis = absoluteCostBasis.add(holding.cost_basis().abs());
        }

        // Both totals are signed, so a short that drops in price adds a profit
        BigDecimal totalPnl = totalMarketValue.subtract(totalCostBasis);

        // No percentage when there is no cost basis to divide by
        BigDecimal totalPnlPercentage = null;
        if (absoluteCostBasis.signum() != 0) {
            totalPnlPercentage = totalPnl.multiply(HUNDRED)
                    .divide(absoluteCostBasis, 4, RoundingMode.HALF_UP);
        }

        List<PortfolioHoldingResponse> portfolioHoldings = new ArrayList<>();
        for (HoldingResponse holding : holdings) {
            // Stays null when the holding has no price or there is no market value to divide by
            BigDecimal portfolioPercentage = null;
            if (holding.market_value() != null && absoluteMarketValue.signum() != 0) {
                portfolioPercentage = holding.market_value().multiply(HUNDRED)
                        .divide(absoluteMarketValue, 4, RoundingMode.HALF_UP);
            }
            portfolioHoldings.add(new PortfolioHoldingResponse(holding, portfolioPercentage));
        }

        return new PortfolioResponse(totalMarketValue, totalCostBasis, totalPnl,
                totalPnlPercentage, missingPrices, portfolioHoldings);
    }
}
