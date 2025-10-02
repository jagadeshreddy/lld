package org.design.moviebookingsystem;

import org.design.moviebookingsystem.pricing.NormalPrice;
import org.design.moviebookingsystem.pricing.PricingStrategy;

import java.util.HashMap;
import java.util.Map;

public class Layout {
    private int rows;
    private int columns;
    private Map<String, Seat> seatsByNumber;
    private Map<Integer, Map<Integer, Seat>> seatsByPosition;

    public Layout(int rows, int columns) {
        this.columns = columns;
        this.rows = rows;
        this.seatsByNumber = new HashMap<>();
        this.seatsByPosition = new HashMap<>();
        this.initializeLayout();
    }

    private void initializeLayout() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                String seatNumber = i + "-" + j;
                addSeat(seatNumber, i, j, new Seat(seatNumber, new NormalPrice()));
            }
        }
    }

    private void addSeat(String seatNumber, int row, int column, Seat seat) {
        this.seatsByNumber.put(seatNumber, seat);
        this.seatsByPosition.computeIfAbsent(row, k -> new HashMap<>()).put(column, seat);
    }

    public void setSeatPricing(String seatNumber, PricingStrategy pricingStrategy) {
        Seat existingSeat = seatsByNumber.get(seatNumber);
        if (existingSeat != null) {
            Seat newSeat = new Seat(seatNumber, pricingStrategy);
            seatsByNumber.put(seatNumber, newSeat);
            for (Map.Entry<Integer, Map<Integer, Seat>> rowEntry : seatsByPosition.entrySet()) {
                for (Map.Entry<Integer, Seat> colEntry : rowEntry.getValue().entrySet()) {
                    colEntry.setValue(newSeat);
                    return;
                }
            }
        }
    }
}
