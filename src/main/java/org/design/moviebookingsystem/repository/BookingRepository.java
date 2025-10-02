package org.design.moviebookingsystem.repository;

import org.design.moviebookingsystem.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingRepository {
    void save(Booking booking);
    Optional<Booking> findById(String bookingId);
    List<Booking> findByUserId(String userId);
}
