package controller;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import service.ApiService;
import service.MovieApiParser;
import model.Movie;
import service.MovieService;
import javafx.scene.control.Label;
import java.util.List;
import java.util.stream.Collectors;

public class MainController {
    @FXML
    private TextField ticketCount;

    @FXML
    private Label priceLabel;

    private Movie selectedMovie;
    @FXML
    private ListView<Movie> movieList;

    @FXML
    private TextField searchField;

    @FXML
    private ImageView posterView;

    private final MovieService movieService = new MovieService();
    private List<Movie> allMovies;


    @FXML
    public void initialize() {


        movieList.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                showMovieDetails(newVal);
            }
        });


        movieList.setCellFactory(param -> new javafx.scene.control.ListCell<Movie>() {
            @Override
            protected void updateItem(Movie m, boolean empty) {
                super.updateItem(m, empty);

                if (empty || m == null) {
                    setText(null);
                } else {
                    setText(m.getTitle() + " (" + m.getYear() + ")");
                }
            }
        });
    }

    @FXML
    public void loadMovies() {
        allMovies = movieService.loadMovies();
        displayMovies(allMovies);
    }


    @FXML
    public void searchMovies() {

        if (allMovies == null) return;

        String keyword = searchField.getText().toLowerCase();

        List<Movie> filtered = allMovies.stream()
                .filter(m -> m.getTitle().toLowerCase().contains(keyword))
                .collect(Collectors.toList());

        displayMovies(filtered);
    }


    @FXML
    public void loadMoviesFromAPI() {

        ApiService api = new ApiService();

        String query = searchField.getText();
        if (query == null || query.isEmpty()) {
            query = "batman";
        }

        String json = api.searchMovies(query);

        List<Movie> movies = MovieApiParser.parse(json);

        displayMovies(movies);
    }


    private void displayMovies(List<Movie> movies) {
        movieList.getItems().clear();

        if (movies != null) {
            movieList.getItems().addAll(movies);
        }
    }


    private void showMovieDetails(Movie m) {


        selectedMovie = m;


        if (m.getPoster() != null && !m.getPoster().equals("N/A")) {
            Image image = new Image(m.getPoster(), true);
            posterView.setImage(image);
        } else {
            posterView.setImage(null);
        }


        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(m.getTitle());
        alert.setHeaderText("Year: " + m.getYear());
        alert.setContentText("Movie selected 🎬");

        alert.showAndWait();

    }


    @FXML
    public void contactUs() {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Contact Us");
        alert.setHeaderText("Cinema System");
        alert.setContentText("Email: cinema@support.com\nPhone: +216 00 000 000");

        alert.showAndWait();
    }


    @FXML
    public void openSeats() {
        try {
            javafx.fxml.FXMLLoader loader =
                    new javafx.fxml.FXMLLoader(getClass().getResource("/view/seat-view.fxml"));

            javafx.scene.Scene scene = new javafx.scene.Scene(loader.load(), 600, 400);

            javafx.stage.Stage stage = new javafx.stage.Stage();
            stage.setTitle("Seat Booking");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    public void calculatePrice() {

        if (selectedMovie == null) return;

        int tickets = Integer.parseInt(ticketCount.getText());

        double price = tickets * 10; // 10 DT per ticket

        priceLabel.setText("Total: " + price + " DT");
    }
    @FXML
    public void payTickets() {

        if (selectedMovie == null) return;

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Payment");
        alert.setHeaderText("Success ✅");
        alert.setContentText("You paid for " + selectedMovie.getTitle());

        alert.showAndWait();
    }
}