package org.design.moviebookingsystem;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Movie {
    private String title;
    private MovieGenre genre;
    private int duration; //minutes
}
