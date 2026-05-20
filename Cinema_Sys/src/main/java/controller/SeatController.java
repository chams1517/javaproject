package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import model.Seat;
import service.SeatService;

import java.util.ArrayList;
import java.util.List;

public class SeatController {

    @FXML
    private GridPane seatGrid;

    private final SeatService seatService = new SeatService();

    private final List<Seat> seats = new ArrayList<>();
    private final List<Seat> selectedSeats = new ArrayList<>();

    @FXML
    public void initialize() {
        seats.addAll(seatService.generateSeats());
        drawSeats();
    }

    private void drawSeats() {

        seatGrid.getChildren().clear();

        int col = 0;
        int row = 0;

        for (Seat seat : seats) {

            Button btn = new Button(seat.getId());
            btn.setPrefSize(60, 40);

            updateButtonStyle(btn, seat);

            btn.setOnAction(e -> {
                if (seat.isBooked()) return;

                if (selectedSeats.contains(seat)) {
                    selectedSeats.remove(seat);
                } else {
                    selectedSeats.add(seat);
                }

                drawSeats();
            });

            seatGrid.add(btn, col, row);

            col++;
            if (col == 5) {
                col = 0;
                row++;
            }
        }
    }

    private void updateButtonStyle(Button btn, Seat seat) {

        if (seat.isBooked()) {
            btn.setStyle("-fx-background-color: red; -fx-text-fill: white;");
        } else if (selectedSeats.contains(seat)) {
            btn.setStyle("-fx-background-color: green; -fx-text-fill: white;");
        } else {
            btn.setStyle("-fx-background-color: lightgray;");
        }
    }

    @FXML
    public void confirmBooking() {

        for (Seat s : selectedSeats) {
            s.setBooked(true);
        }

        selectedSeats.clear();
        drawSeats();
    }
}