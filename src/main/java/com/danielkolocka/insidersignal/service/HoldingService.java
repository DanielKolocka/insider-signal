package com.danielkolocka.insidersignal.service;

import com.danielkolocka.insidersignal.dto.HoldingRequest;
import com.danielkolocka.insidersignal.dto.UpdateHoldingRequest;
import com.danielkolocka.insidersignal.entity.Holding;
import com.danielkolocka.insidersignal.dto.HoldingResponse;
import com.danielkolocka.insidersignal.price.PriceProvider;
import com.danielkolocka.insidersignal.repository.HoldingRepository;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class HoldingService {

    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);

    private final HoldingRepository holdingRepository;
    private final PriceProvider priceProvider;
    public HoldingService(HoldingRepository holdingRepository, PriceProvider priceProvider) {
        this.holdingRepository = holdingRepository;
        this.priceProvider = priceProvider;
    }

    @Transactional(readOnly = true)
    public List<HoldingResponse> getAll() {
        List<Holding> holdings = holdingRepository.findAll();
        Stream<HoldingResponse> holdingResponses = holdings.stream().map(this::toResponse);
        return holdingResponses.toList();
    }

    @Transactional(readOnly = true)
    public HoldingResponse get(String ticker) {
        Optional<Holding> holding = holdingRepository.findByTicker(normalize(ticker));
        return holding.map(this::toResponse).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Holding doesn't exist: " + normalize(ticker)));
    }

    @Transactional
    public HoldingResponse create(HoldingRequest req) {
        String ticker = normalize(req.ticker());
        if (holdingRepository.existsByTicker(ticker)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Holding already exists: " + ticker);
        }
        Holding newHolding = new Holding(ticker, req.shares(), req.avg_cost());
        return toResponse(holdingRepository.save(newHolding));
    }

    @Transactional
    public HoldingResponse update(String ticker, UpdateHoldingRequest req) {
        String stock = normalize(ticker);
        Holding holding = holdingRepository.findByTicker(stock)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Holding not found: " + stock));
        holding.setShares(req.shares());
        holding.setAvg_cost(req.avg_cost());
        return toResponse(holding);
    }

    @Transactional
    public void delete(String ticker) {
        Holding holding = holdingRepository.findByTicker(normalize(ticker))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Holding not found: " + normalize(ticker)));
        holdingRepository.delete(holding);
    }


    private String normalize(String ticker) {
        return ticker.trim().toUpperCase();
    }
    private HoldingResponse toResponse(Holding holding) {
        BigDecimal shares = holding.getShares();
        BigDecimal avgCost = holding.getAvg_cost();
        BigDecimal costBasis = shares.multiply(avgCost);

        // Price is null when Finnhub is down or doesn't know the ticker
        BigDecimal price = priceProvider.getPrice(holding.getTicker()).orElse(null);

        BigDecimal marketValue = null;
        BigDecimal pnl = null;
        BigDecimal pnlPercentage = null;
        if (price != null) {
            marketValue = shares.multiply(price);
            pnl = marketValue.subtract(costBasis);
            // No percentage when there is no cost basis (avg_cost of 0) to divide by
            if (costBasis.signum() != 0) {
                pnlPercentage = pnl.multiply(HUNDRED).divide(costBasis.abs(), 4, RoundingMode.HALF_UP);
            }
        }

        return new HoldingResponse(holding.getTicker(), shares, avgCost,
                price, marketValue, costBasis, pnl, pnlPercentage);
    }
}

