package com.danielkolocka.insidersignal.controller;

import com.danielkolocka.insidersignal.model.HoldingResponse;
import com.danielkolocka.insidersignal.service.HoldingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/holdings")
public class HoldingController {
    private final HoldingService holdingService;

    public HoldingController(HoldingService holdingService) {
        this.holdingService = holdingService;
    }

    @GetMapping
    public List<HoldingResponse> getAll() {
        return holdingService.findAll();
    }
}
