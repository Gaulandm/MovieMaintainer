package gaulandm;

import gaulandm.model.*;
import gaulandm.view.*;
import gaulandm.view.tableModel.MovieDataProvider;
import gaulandm.view.tableModel.MovieTableModel;


import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;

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

    private void initCRUDOptions() {
        CRUDOptions.put("See Users", this::seeUsers);
        CRUDOptions.put("Remove", this::removeMovie);
        CRUDOptions.put("Update", this::updateMovie);
        CRUDOptions.put("submitUpdateMovie", this::submitUpdateMovie);
    }

    private void exit() throws IOException {
        container.saveMovies(loader);
        System.exit(0);
    }

    private void actionMovies() {

        table.filterRegisteredOnly(false);

        table.enableCreateButton(currentUser.isOperator());
        model.setOperatorColumnsVisible(currentUser.isOperator());
        frame.showMovieTable();
    }

    private void seeUsers(int index) {
        usersDialog.removeUsers();
        if (container.getUsers(index).isEmpty()) {
            usersDialog.setVisibility(false);
            return;
        }

        for (User user : container.getUsers(index)) {
            usersDialog.setUser(user.getName(), index);
        }

        usersDialog.refreshPane();
        usersDialog.setVisibility(true);
    }

    private void updateMovie(int rowIndex) {
        updateDialog.setFields(model.getFields(rowIndex), model.getTitles(), rowIndex);
        updateDialog.refreshUpdateDialog();
        updateDialog.setVisibility(true);
    }



    private void closeSeeUsers() {
        usersDialog.setVisibility(false);
    }

    private void changeUser() {
        userChangeDialog.setContent(currentUser.getName());
        userChangeDialog.setVisibility(true);
    }

    private void myRegistrations() {
        table.filterRegisteredOnly(true);
        table.enableCreateButton(currentUser.isOperator());
        model.setOperatorColumnsVisible(currentUser.isOperator());
        frame.showMovieTable();
    }

    private void setUser() {
        currentUser.setName(userChangeDialog.getContent());
        userChangeDialog.setVisibility(false);
    }

    private void removeUser(int rowIndex, String name) {
        container.getMovie(rowIndex).removeUser(name);
        table.refreshTable();
        seeUsers(rowIndex);
    }

    private void createMovie() {
        createDialog.setVisibility(true);
    }

    private void submitNewMovie() {

        HashMap<String, Object> data = createDialog.getContent();
        Movie movie = new Movie((String)data.get("Title"), (String)data.get("Room"), (Date)data.get("Date"), (Integer)data.get("Registered Users"));

        container.addMovie(movie);
        table.refreshTable();
        createDialog.setVisibility(false);
    }

    private void removeMovie(int rowIndex) {
        container.removeMovie(rowIndex);
        table.refreshTable();
    }

    private void submitUpdateMovie(int rowIndex) {
        HashMap<String, Object> data = updateDialog.getContent();

        container.getMovie(rowIndex).setTitle((String)data.get("Title"));
        container.getMovie(rowIndex).setRoom((String)data.get("Room"));
        container.getMovie(rowIndex).setDate((Date)data.get("Date"));
        container.getMovie(rowIndex).setMax((Integer)data.get("Registered Users"));

        table.refreshTable();
        updateDialog.setVisibility(false);
    }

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
