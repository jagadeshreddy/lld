package org.design.moviebookingsystem.pricing;

import java.math.BigDecimal;

public class VIPPrice implements PricingStrategy {
    private static final BigDecimal PRICE = new BigDecimal("30.0");

    @Override
    public BigDecimal getPrice() {
        return PRICE;
    }
}
