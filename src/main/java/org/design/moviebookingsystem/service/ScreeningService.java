package org.design.moviebookingsystem.service;

import org.design.moviebookingsystem.Movie;
import org.design.moviebookingsystem.Room;
import org.design.moviebookingsystem.Screening;

import java.time.LocalDateTime;
import java.util.List;

public interface ScreeningService {
    void scheduleScreening(Movie movie, Room room, LocalDateTime startTime, LocalDateTime endTime);

    List<Screening> getScreeningForMovie(Movie movie);

    boolean isRoomAvailable(Room room, LocalDateTime startTime, LocalDateTime endTime);

}
