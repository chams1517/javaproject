package service;

import model.Seat;

import java.util.ArrayList;
import java.util.List;

public class SeatService {

    public List<Seat> generateSeats() {
        List<Seat> seats = new ArrayList<>();

        String rows = "ABC";
        int cols = 5;

        for (char r : rows.toCharArray()) {
            for (int i = 1; i <= cols; i++) {
                seats.add(new Seat(r + String.valueOf(i)));
            }
        }

        return seats;
    }
}