package com.danielkolocka.insidersignal.controller;

import com.danielkolocka.insidersignal.dto.HoldingRequest;
import com.danielkolocka.insidersignal.dto.HoldingResponse;
import com.danielkolocka.insidersignal.dto.UpdateHoldingRequest;
import com.danielkolocka.insidersignal.service.HoldingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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
        return holdingService.getAll();
    }

    @GetMapping("/{ticker}")
    public HoldingResponse get(@PathVariable String ticker) {
        return holdingService.get(ticker);
    }

    @PostMapping
    public HoldingResponse create(@Valid @RequestBody HoldingRequest req) {
        return holdingService.create(req);
    }

    @PutMapping("/{ticker}")
    public HoldingResponse update(@PathVariable String ticker, @Valid @RequestBody UpdateHoldingRequest req) {
        return holdingService.update(ticker, req);
    }

    @DeleteMapping("/{ticker}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String ticker) {
        holdingService.delete(ticker);
    }


}
