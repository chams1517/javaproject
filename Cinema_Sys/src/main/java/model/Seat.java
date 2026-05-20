package model;

public class Seat {
    private String id;
    private boolean booked;

    public Seat(String id) {
        this.id = id;
        this.booked = false;
    }

    public String getId() {
        return id;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }
}