package com.danielkolocka.insidersignal.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record UpdateHoldingRequest(
        @NotNull @Digits(integer = 12, fraction = 8) BigDecimal shares,
        @NotNull @PositiveOrZero @Digits(integer = 12, fraction = 8) BigDecimal avg_cost
) {
}
