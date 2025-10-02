package org.design.moviebookingsystem;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Room {
    private String roomNumber;
    private Layout layout;
}
