package com.danielkolocka.insidersignal.price;

import java.math.BigDecimal;

public interface PriceProvider {

    BigDecimal getPrice(String ticker);
}
