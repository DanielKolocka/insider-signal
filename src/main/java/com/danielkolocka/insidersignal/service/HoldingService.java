package com.danielkolocka.insidersignal.service;

import com.danielkolocka.insidersignal.dto.HoldingRequest;
import com.danielkolocka.insidersignal.dto.UpdateHoldingRequest;
import com.danielkolocka.insidersignal.entity.Holding;
import com.danielkolocka.insidersignal.dto.HoldingResponse;
import com.danielkolocka.insidersignal.repository.HoldingRepository;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class HoldingService {

    private final HoldingRepository holdingRepository;
    public HoldingService(HoldingRepository holdingRepository) {
        this.holdingRepository = holdingRepository;
    }

    @Transactional
    public List<HoldingResponse> getAll() {
        List<Holding> holdings = holdingRepository.findAll();
        Stream<HoldingResponse> holdingResponses = holdings.stream().map(this::toResponse);
        return holdingResponses.toList();
    }

    @Transactional
    public HoldingResponse get(String ticker) {
        Optional<Holding> holding = holdingRepository.findByTicker(normalize(ticker));
        return holding.map(this::toResponse).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Holding doesn't exist: " + normalize(ticker)));
    }

    @Transactional(readOnly = true)
    public HoldingResponse create(HoldingRequest req) {
        String ticker = normalize(req.ticker());
        if (holdingRepository.existsByTicker(ticker)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Holding already exists: " + ticker);
        }
        Holding newHolding = new Holding(ticker, req.shares());
        return toResponse(holdingRepository.save(newHolding));
    }

    @Transactional(readOnly = true)
    public HoldingResponse update(String ticker, UpdateHoldingRequest req) {
        String stock = normalize(ticker);
        Holding holding = holdingRepository.findByTicker(stock)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Holding not found: " + stock));
        holding.setShares(req.shares());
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
        return new HoldingResponse(holding.getTicker(), holding.getShares());
    }
}

