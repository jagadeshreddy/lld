package org.design.moviebookingsystem.pricing;

import java.math.BigDecimal;

public class PremiumRate implements PricingStrategy{

    private static final BigDecimal PRICE = new BigDecimal("18.0");

    @Override
    public BigDecimal getPrice() {
        return PRICE;
    }
}
