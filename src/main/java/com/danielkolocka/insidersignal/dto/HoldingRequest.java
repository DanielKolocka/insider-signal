package com.danielkolocka.insidersignal.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record HoldingRequest(
        @NotBlank @Size(max=8) @Pattern(regexp = "[A-Za-z.]+") String ticker,
        @NotNull @Digits(integer = 12, fraction = 8)BigDecimal shares,
        @NotNull @PositiveOrZero @Digits(integer = 12, fraction = 8) BigDecimal avg_cost
        ) {
}
