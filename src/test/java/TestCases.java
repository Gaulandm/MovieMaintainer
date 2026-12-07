
import gaulandm.model.Movie;
import gaulandm.model.MovieContainer;
import gaulandm.model.User;
import gaulandm.view.MovieTable;
import gaulandm.view.tableModel.MovieDataProvider;
import gaulandm.view.tableModel.MovieTableModel;
import org.junit.jupiter.api.Test;


import java.awt.event.ActionListener;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;


public class TestCases {

    @Test()
    public void testFilter() {
        ActionListener listener = _ -> {

        };

        MovieContainer container = new MovieContainer(null);
        User currentUser = new User("test");


        MovieDataProvider provider = new MovieDataProvider() {
            @Override
            public int getRowCount() {
                return container.getMoviesCount();
            }

            @Override
            public String getTitle(int rowIndex) {
                return container.getMovie(rowIndex).getTitle();
            }

            @Override
            public String getRoom(int rowIndex) {
                return container.getMovie(rowIndex).getRoom();
            }

            @Override
            public Date getDate(int rowIndex) {
                return container.getMovie(rowIndex).getDate();
            }

            @Override
            public int getMaxUsers(int rowIndex) {
                return container.getMovie(rowIndex).getMaxUsers();
            }

            @Override
            public int getRegisteredUsers(int rowIndex) {
                return container.getMovie(rowIndex).getUsers().size();
            }

            @Override
            public boolean isRegistered(int rowIndex) {
                return container.getMovie(rowIndex).isRegistered(currentUser.getName());
            }

            @Override
            public void setRegistered(int rowIndex, boolean value) {
                if (value) {
                    container.getMovie(rowIndex).addUser(currentUser.getName());
                }
                else {
                    container.getMovie(rowIndex).removeUser(currentUser.getName());
                }
            }
        };

        MovieTableModel model = new MovieTableModel(provider);

        MovieTable table = new MovieTable(model, listener);

        container.addMovie(new Movie("Spiderman", "RK344", new Date(), 10));
        container.addMovie(new Movie("Spiderman 2", "LE542", new Date(), 1));

        container.getMovie(1).addUser(currentUser.getName());
        container.getMovie(1).addUser("test2");
        container.getMovie(0).addUser("test3");
        container.getMovie(0).addUser("test4");
        container.getMovie(0).addUser("test5");


        table.filterRegisteredOnly(true);

        Object value = table.getValueAt(0, 3);

        assertEquals("1/1", value.toString());

        value = table.getValueAt(0, 0);

        assertEquals("Spiderman 2", value.toString());

        value = table.getValueAt(0, 1);

        assertEquals("LE542", value.toString());

        boolean registered = provider.isRegistered(0);

        assertFalse(registered);

        registered = provider.isRegistered(1);

        assertTrue(registered);

        int max = provider.getMaxUsers(1);

        assertEquals(1, max);

        int count = provider.getRowCount();

        assertEquals(2, count);

        int users = provider.getRegisteredUsers(0);

        assertEquals(3, users);
    }

    @Test()
    public void userOperator() {
        User user = new User("Test");

        assertFalse(user.isOperator());
    }

    @Test()
    public void getUserFromMovie() {
        Movie movie = new Movie("Spiderman", "RK344", new Date(), 1);

        movie.addUser("asd");
        movie.addUser("asd2");

        assertEquals(1, movie.getUsers().size());
    }

    @Test()
    public void testContainer() {

        MovieContainer container = new MovieContainer(null);

        container.addMovie(new Movie("Spiderman", "RK344", new Date(), 10));
        container.addMovie(new Movie("Spiderman 2", "LE542", new Date(), 1));

        assertEquals(2, container.getMoviesCount());
    }

}
