package org.design.moviebookingsystem;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class Ticket {
    private final Screening screening;
    private final Seat seat;
    private final BigDecimal price;

    public Ticket(Screening screening, Seat seat, BigDecimal price) {
        this.screening = screening;
        this.seat = seat;
        this.price = price;
    }
}
