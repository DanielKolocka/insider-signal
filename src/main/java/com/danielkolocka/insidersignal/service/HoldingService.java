package com.danielkolocka.insidersignal.service;

import com.danielkolocka.insidersignal.model.HoldingResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HoldingService {

    public List<HoldingResponse> findAll() {
        HoldingResponse holding1 = new HoldingResponse("AFRM", 30);
        HoldingResponse holding2 = new HoldingResponse("AMZN", 15);
        HoldingResponse holding3 = new HoldingResponse("DAVE", 6);
        return List.of(holding1, holding2, holding3);
    }
}

