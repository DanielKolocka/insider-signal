package com.danielkolocka.insidersignal.service;

import com.danielkolocka.insidersignal.entity.Holding;
import com.danielkolocka.insidersignal.model.HoldingResponse;
import com.danielkolocka.insidersignal.repository.HoldingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
public class HoldingService {

    private final HoldingRepository holdingRepository;
    public HoldingService(HoldingRepository holdingRepository) {
        this.holdingRepository = holdingRepository;
    }

    public List<HoldingResponse> findAll() {
        List<Holding> holdings = holdingRepository.findAll();
        Stream<HoldingResponse> holdingResponses = holdings.stream().map(holding -> new HoldingResponse(holding.getTicker(), holding.getShares()));
        return holdingResponses.toList();
    }
}

