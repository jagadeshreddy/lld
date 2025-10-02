package org.design.moviebookingsystem.pricing;

import java.math.BigDecimal;

public class NormalPrice implements PricingStrategy {

    private static final BigDecimal PRICE = new BigDecimal("10.0");

    @Override
    public BigDecimal getPrice() {
        return PRICE;
    }
}
