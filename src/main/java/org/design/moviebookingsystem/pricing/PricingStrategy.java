package org.design.moviebookingsystem.pricing;

import java.math.BigDecimal;

public interface PricingStrategy {
    BigDecimal getPrice();
}
