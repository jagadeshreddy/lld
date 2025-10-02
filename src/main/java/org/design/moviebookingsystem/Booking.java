package org.design.moviebookingsystem;

import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class Booking {
    private final String bookingId;
    private final User user;
    private final List<Ticket> tickets;
    private BookingStatus status;
    private final LocalDateTime bookingTime;
    private final LocalDateTime expiryTime;
    private PaymentInfo paymentInfo;

    public Booking(User user) {
        this.bookingId = UUID.randomUUID().toString();
        this.user = user;
        this.tickets = new ArrayList<>();
        this.status = BookingStatus.PENDING;
        this.bookingTime = LocalDateTime.now();
        this.expiryTime = bookingTime.plusMinutes(15);
    }

    public void addTicket(Ticket ticket) {
        if (status != BookingStatus.PENDING) {
            throw new IllegalStateException("cannot add tickets to a " + status + " booking");
        }
        tickets.add(ticket);
    }

    public BigDecimal getTotalAmount() {
        return tickets.stream()
                .map(Ticket::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void confirm(PaymentInfo paymentInfo) {
        if (status != BookingStatus.PENDING) {
            throw new IllegalStateException("Cannot confirm a " + status + " booking ");
        }
        if (LocalDateTime.now().isAfter(expiryTime)) {
            throw new IllegalStateException("Booking has expired");
        }
        this.paymentInfo = paymentInfo;
        this.status = BookingStatus.SUCCESS;
    }

    public void cancel() {
        if (status == BookingStatus.CANCELLED) {
            throw new IllegalStateException("Booking is already cancelled");
        }
        this.status = BookingStatus.CANCELLED;
    }

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expiryTime) && status == BookingStatus.PENDING;
    }

    public void expire() {
        this.status = BookingStatus.EXPIRED;
    }
}
