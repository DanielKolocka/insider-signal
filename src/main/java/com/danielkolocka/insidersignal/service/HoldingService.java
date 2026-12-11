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
//        HoldingResponse holding1 = new HoldingResponse("AFRM", 30);
//        HoldingResponse holding2 = new HoldingResponse("AMZN", 15);
//        HoldingResponse holding3 = new HoldingResponse("DAVE", 6);
//        return List.of(holding1, holding2, holding3);
        List<Holding> holdings = holdingRepository.findAll();
        Stream<HoldingResponse> holdingResponses = holdings.stream().map(holding -> new HoldingResponse(holding.getTicker(), holding.getShares()));
        return holdingResponses.toList();
    }
}

