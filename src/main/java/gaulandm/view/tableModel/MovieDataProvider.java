package gaulandm.view.tableModel;

import java.util.Date;

/**
 * Proper interface for getting data from the movie container
 */
public interface MovieDataProvider {
    /**
     * Returns the count of the movies
     * @return movies count
     */
    int getRowCount();

    /**
     * Returns the title of the movie at the specified index
     * @param rowIndex the index of the movie
     * @return the title of the movie
     */
    String getTitle(int rowIndex);

    /**
     * Returns the room of the movie at the specified index
     * @param rowIndex the index of the movie
     * @return the room of the movie
     */
    String getRoom(int rowIndex);

    /**
     * Returns the date of the movie at the specified index
     * @param rowIndex the index of the movie
     * @return the start date of the movie
     */
    Date getDate(int rowIndex);

    /**
     * Returns the maximum possible registered users count of the movie at the specified index
     * @param rowIndex the index of the movie
     * @return the maximum possible registered users count of the movie
     */
    int getMaxUsers(int rowIndex);

    /**
     * Returns the currently registered users count of the movie at the specified index
     * @param rowIndex the index of the movie
     * @return the currently registered users count of the movie
     */
    int getRegisteredUsers(int rowIndex);

    /**
     * Returns whether the current user provided in the interface registered for movie at the specified index
     * @param rowIndex the index of the movie
     * @return whether the user has registered the movie
     */
    boolean isRegistered(int rowIndex);

    /**
     * Sets user registered for the movie if possible
     * @param rowIndex the index of the movie
     */
    void setRegistered(int rowIndex, boolean value);
}
