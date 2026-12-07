package gaulandm.model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Responsible for saving the movies list into a txt file
 */
public class MoviesLoader {

    private static final String path = "C:\\Users\\gaula\\IdeaProjects\\" +
            "MovieMaintainer\\src\\main\\resources\\movies.txt";

    /**
     * Loads the movies from txt
     * @return the movies loaded from txt
     * @throws IOException if there's an invalid txt
     * @throws ClassNotFoundException if it couldn't read valid object from txt
     */
    public List<Movie> load() throws IOException, ClassNotFoundException {
        List<Movie> movies = new ArrayList<>();

        if (!new File(path).exists()) {
            init();
        }

        ObjectInputStream is = new ObjectInputStream(new FileInputStream(path));

        int size = is.readInt();

        for (int i = 0; i < size; i++) {
            movies.add((Movie)is.readObject());
        }

        is.close();

        return movies;
    }

    /**
     * Creates a txt to write in if not present
     * @throws IOException if the path is wrong
     */
    private void init() throws IOException {
        ObjectOutputStream os = new ObjectOutputStream(new FileOutputStream(path));

        os.writeInt(0);

        os.close();
    }

    /**
     * Saves the movies in the txt
     * @param movies the movies to be saved
     * @throws IOException if the path is wrong
     */
    public void save(List<Movie> movies) throws IOException {

        ObjectOutputStream os = new ObjectOutputStream(new FileOutputStream(path));

        os.writeInt(movies.size());

        for (Movie movie : movies) {
            os.writeObject(movie);
        }

        os.close();
    }


}
