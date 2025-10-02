package org.design.moviebookingsystem.service.impl;

import org.design.moviebookingsystem.Movie;
import org.design.moviebookingsystem.Room;
import org.design.moviebookingsystem.Screening;
import org.design.moviebookingsystem.service.ScreeningService;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class ScreeningServiceImpl implements ScreeningService {

    private final ConcurrentHashMap<String, List<Screening>> screeningByMovie = new ConcurrentHashMap<>();


    @Override
    public void scheduleScreening(Movie movie, Room room, LocalDateTime startTime, LocalDateTime endTime) {

    }

    @Override
    public List<Screening> getScreeningForMovie(Movie movie) {
        return Collections.emptyList();
    }

    @Override
    public boolean isRoomAvailable(Room room, LocalDateTime startTime, LocalDateTime endTime) {
        return false;
    }
}
