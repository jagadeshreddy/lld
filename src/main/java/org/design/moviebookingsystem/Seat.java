package org.design.moviebookingsystem;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.design.moviebookingsystem.pricing.PricingStrategy;

@Getter
@AllArgsConstructor
public class Seat {
    private String seatNumber;
    public PricingStrategy pricingStrategy;
}
