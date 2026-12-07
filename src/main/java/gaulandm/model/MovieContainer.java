package gaulandm.model;

import java.io.IOException;
import java.util.*;

public class MovieContainer {

    private final List<Movie> movies;

    public MovieContainer(List<Movie> movies) {
        this.movies = movies == null ? new ArrayList<>() : movies;
    }

    public Movie getMovie(int index) {
        return movies.get(index);
    }

    public void saveMovies(MoviesLoader loader) throws IOException {
        loader.save(movies);
    }

    public List<User> getUsers(int index) {
        return movies.get(index).getUsers();
    }

    public void removeMovie(int index) {
        movies.remove(index);
    }

    public int getMoviesCount() {
        return movies.size();
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
    }

}
