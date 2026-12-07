package gaulandm;

import gaulandm.model.*;
import gaulandm.view.*;
import gaulandm.view.tableModel.MovieDataProvider;
import gaulandm.view.tableModel.MovieTableModel;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;

/**
 * Routes all the call made from gui and starts the whole application
 *
 */
public class Controller implements ActionListener {

    private final MainFrame frame;
    private final User currentUser;
    private final MoviesLoader loader;
    private final MovieContainer container;
    private final MovieTableModel model;
    private final MenuPanel menu;
    private final MovieTable table;
    private final ChangeUserNameDialog userChangeDialog;
    private final CreateDialog createDialog;
    private final SeeUsersDialog usersDialog;
    private final UpdateDialog updateDialog;
    private final HashMap<String, Command> options;
    private final HashMap<String, ButtonCommand> CRUDOptions;

    /**
     * Handles the initialization of the app, registers callbacks
     * @throws IOException if the movie loader had an error this will be thrown
     * @throws ClassNotFoundException thrown if serialized object not found
     */
    public Controller() throws IOException, ClassNotFoundException {
        this.currentUser = new User("gaulandm");
        this.loader = new MoviesLoader();
        this.container = new MovieContainer(loader.load());
        this.model = new MovieTableModel(getProvider());
        this.menu = new MenuPanel();
        this.table = new MovieTable(model, this);
        this.frame = new MainFrame("Movie Maintainer", table, menu);
        this.userChangeDialog = new ChangeUserNameDialog(frame, this);
        this.createDialog = new CreateDialog(frame, this, model);
        this.usersDialog = new SeeUsersDialog(frame, this);
        this.updateDialog = new UpdateDialog(frame, this);
        this.options = new HashMap<>();
        this.CRUDOptions = new HashMap<>();

        initOptions();
        initCRUDOptions();

        frame.showMenu();
        frame.enableFrame();
    }

    /**
     * Creates the appropriate interface for communication between controller and view.
     * @return the callbacks needed from model
     */
    private MovieDataProvider getProvider() {
        return new MovieDataProvider() {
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
    }

    /**
     * Creates menu callbacks.
     */
    private void initOptions() {
        options.put("Movies", this::actionMovies);
        options.put("My registrations", this::myRegistrations);
        options.put("Change user", this::changeUser);
        options.put("Exit", () -> {
            try {
                exit();
            } catch (Exception e) {
                System.out.println("Ohh no");
            }
        });
        options.forEach((title, _) -> menu.addMenuOption(title, this));

        options.put("Back", frame::showMenu);
        options.put("submitUser", this::setUser);
        options.put("Create", this::createMovie);
        options.put("submitCreate", this::submitNewMovie);
        options.put("BackSeeUsers", this::closeSeeUsers);
    }

    /**
     * Creates callbacks that need index.
     */
    private void initCRUDOptions() {
        CRUDOptions.put("See Users", this::seeUsers);
        CRUDOptions.put("Remove", this::removeMovie);
        CRUDOptions.put("Update", this::updateMovie);
        CRUDOptions.put("submitUpdateMovie", this::submitUpdateMovie);
    }

    /**
     * Saves it to txt before exiting
     * @throws IOException thrown if file handling was not correct
     */
    private void exit() throws IOException {
        container.saveMovies(loader);
        System.exit(0);
    }

    /**
     * Fires when all movies get shown.
     */
    private void actionMovies() {

        table.filterRegisteredOnly(false);

        table.enableCreateButton(currentUser.isOperator());
        model.setOperatorColumnsVisible(currentUser.isOperator());
        frame.showMovieTable();
    }

    /**
     * Fires when the removeUsers dialog opens
     * @param rowIndex the index of the movie we want to remove users from
     */
    private void seeUsers(int rowIndex) {
        usersDialog.removeUsers();
        if (container.getUsers(rowIndex).isEmpty()) {
            usersDialog.setVisibility(false);
            return;
        }

        for (User user : container.getUsers(rowIndex)) {
            usersDialog.addUser(user.getName(), rowIndex);
        }

        usersDialog.refreshPane();
        usersDialog.setVisibility(true);
    }

    /**
     * Fires when the update dialog opens
     * @param rowIndex the index of the movie we want to remove users from
     */
    private void updateMovie(int rowIndex) {
        updateDialog.setFields(model.getFields(rowIndex), model.getTitles(), rowIndex);
        updateDialog.refreshUpdateDialog();
        updateDialog.setVisibility(true);
    }

    /**
     * Fires when see Users dialog closes
     */
    private void closeSeeUsers() {
        usersDialog.setVisibility(false);
    }

    /**
     * Fires when username change dialog opens
     */
    private void changeUser() {
        userChangeDialog.setContent(currentUser.getName());
        userChangeDialog.setVisibility(true);
    }

    /**
     * Fires when registered movies dialog opens
     */
    private void myRegistrations() {
        table.filterRegisteredOnly(true);
        table.enableCreateButton(currentUser.isOperator());
        model.setOperatorColumnsVisible(currentUser.isOperator());
        frame.showMovieTable();
    }

    /**
     * Fires when new username was submitted
     */
    private void setUser() {
        currentUser.setName(userChangeDialog.getContent());
        userChangeDialog.setVisibility(false);
    }

    /**
     * Fires when a user wants to be removed.
     * @param rowIndex the index of the movie
     * @param name the name of the user we want to remove
     */
    private void removeUser(int rowIndex, String name) {
        container.getMovie(rowIndex).removeUser(name);
        table.refreshTable();
        seeUsers(rowIndex);
    }

    /**
     * Fires when a create dialog wants to be opened
     */
    private void createMovie() {
        createDialog.setVisibility(true);
    }

    /**
     * Fires when a new movie is submitted
     */
    private void submitNewMovie() {

        HashMap<String, Object> data = createDialog.getContent();
        Movie movie = new Movie((String)data.get("Title"), (String)data.get("Room"), (Date)data.get("Date"), (Integer)data.get("Registered Users"));

        container.addMovie(movie);
        table.refreshTable();
        createDialog.setVisibility(false);
    }

    /**
     * Fires when a movie is removed.
     * @param rowIndex the index of the movie
     */
    private void removeMovie(int rowIndex) {
        container.removeMovie(rowIndex);
        table.refreshTable();
    }

    /**
     * Fires when a movie wants to be updated.
     * @param rowIndex the index of the movie
     */
    private void submitUpdateMovie(int rowIndex) {
        HashMap<String, Object> data = updateDialog.getContent();

        container.getMovie(rowIndex).setTitle((String)data.get("Title"));
        container.getMovie(rowIndex).setRoom((String)data.get("Room"));
        container.getMovie(rowIndex).setDate((Date)data.get("Date"));
        container.getMovie(rowIndex).setMax((Integer)data.get("Registered Users"));

        table.refreshTable();
        updateDialog.setVisibility(false);
    }

    /**
     * Handles all the necessary events coming from anything
     * @param e the information the event contains
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        String[] args = e.getActionCommand().split("\\|");

        if (CRUDOptions.get(args[0]) != null) {
            CRUDOptions.get(args[0]).execute(Integer.parseInt(args[1]));
            return;
        }

        if (args[0].equals("removeUser")) {
            removeUser(Integer.parseInt(args[1]), args[2]);
            return;
        }

        options.get(e.getActionCommand()).execute();

    }
}
