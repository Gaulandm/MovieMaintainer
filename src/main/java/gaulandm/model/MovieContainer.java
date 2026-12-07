package gaulandm.model;

import java.io.IOException;
import java.util.*;

/**
 * Responsible for handling multiple movies
 */
public class MovieContainer {

    private final List<Movie> movies;

    /**
     * Initializes container with the appropriate list or just creates an empty if null
     * @param movies the list the container will use
     */
    public MovieContainer(List<Movie> movies) {
        this.movies = movies == null ? new ArrayList<>() : movies;
    }

    /**
     * Gets the movie
     * @param index the index of the movie
     * @return the movie
     */
    public Movie getMovie(int index) {
        return movies.get(index);
    }

    /**
     * Saves the movie with the moviesLoader
     * @param loader the loader it will use to save it
     * @throws IOException if loader gives error it will be an IOException
     */
    public void saveMovies(MoviesLoader loader) throws IOException {
        loader.save(movies);
    }

    /**
     * Gets the users of the movie
     * @param index the movie of the index
     * @return the users list
     */
    public List<User> getUsers(int index) {
        return movies.get(index).getUsers();
    }

    /**
     * Removes movie from container
     * @param index the index of the movie
     */
    public void removeMovie(int index) {
        movies.remove(index);
    }

    /**
     * Gets the count of movies
     * @return the count of movies
     */
    public int getMoviesCount() {
        return movies.size();
    }

    /**
     * Add new movie to container
     * @param movie the movie to be added
     */
    public void addMovie(Movie movie) {
        movies.add(movie);
    }

}
