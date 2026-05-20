package service;

import com.google.gson.Gson;
import model.Movie;
import model.MovieResponse;

import java.util.List;

public class MovieApiParser {

    public static List<Movie> parse(String json) {

        Gson gson = new Gson();

        MovieResponse response = gson.fromJson(json, MovieResponse.class);

        return response.getSearch();
    }
}