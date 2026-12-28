package com.danielkolocka.insidersignal.price;

import java.math.BigDecimal;
import java.util.Optional;

public interface PriceProvider {

    Optional<BigDecimal> getPrice(String ticker);
}
