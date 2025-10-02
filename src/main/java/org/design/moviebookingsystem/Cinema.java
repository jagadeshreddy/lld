package org.design.moviebookingsystem;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Cinema {
    private String name;
    private String location;
    private List<Room> rooms;

    public Cinema(String name, String location) {
        this.name = name;
        this.location = location;
        this.rooms = new ArrayList<>();
    }

    public void addRoom(Room room) {
        this.rooms.add(room);
    }
}
