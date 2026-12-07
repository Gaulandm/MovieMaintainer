package gaulandm.model;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Responsible for modeling movies
 */
public class Movie implements Serializable {
    private String title;
    private String room;
    private Date date;

    private int max;
    private final List<User> registeredUsers;

    /**
     * Constructor for movie
     * @param title title of movie
     * @param room room it will be taken
     * @param date the date it will start
     * @param max the maximum number of people the room can hold
     */
    public Movie(String title, String room, Date date, int max) {
        this.title = title;
        this.room = room;
        this.date = date;
        this.max = max;

        registeredUsers = new ArrayList<>();
    }

    /**
     * Unregisters the user from the movie if it was
     * @param name the name of the user to be unregistered
     */
    public void removeUser(String name) {

        registeredUsers.removeIf((registeredUser) -> registeredUser.getName().equals(name));
    }

    /**
     * Registers the user for the movie if there is free place
     * @param name the name of the user to be registered
     */
    public void addUser(String name) {
        if (isRegistered(name)) {
            return;
        }

        if (registeredUsers.size() >= max) {
            return;
        }
        registeredUsers.add(new User(name));
    }

    /**
     * Gets the title of the movie
     * @return the title of the movie
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title for the movie
     * @param title the new title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Sets the max users for the movie
     * @param max the new max users
     */
    public void setMax(int max) {
        this.max = max;
    }

    /**
     * Sets the room for the movie
     * @param room the new room
     */
    public void setRoom(String room) {
        this.room = room;
    }

    /**
     * Sets the date for the movie
     * @param date the new date
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * Gets the room of the movie
     * @return the room of the movie
     */
    public String getRoom() {
        return room;
    }

    /**
     * Gets the date of the movie
     * @return the date of the movie
     */
    public Date getDate() {
        return date;
    }

    /**
     * Gets the maximum possible users of the movie
     * @return the maximum possible users of the movie
     */
    public int getMaxUsers() {
        return max;
    }

    /**
     * Gets the registered users of the movie
     * @return the registered users list of the movie
     */
    public List<User> getUsers() {
        return registeredUsers;
    }

    /**
     * Gets if the specified user is registered
     * @param name name of the user
     * @return true if registered
     */
    public boolean isRegistered(String name) {

        if (registeredUsers.isEmpty()) {
            return false;
        }

        for (User registeredUser : registeredUsers) {
            if (registeredUser.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

}
