package service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import model.Movie;

import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class MovieService {

    public List<Movie> loadMovies() {
        try {
            Gson gson = new Gson();

            FileReader reader = new FileReader(
                    "src/main/resources/data/movies.json"
            );

            Type listType = new TypeToken<List<Movie>>() {}.getType();

            List<Movie> movies = gson.fromJson(reader, listType);

            reader.close();
            return movies;

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}