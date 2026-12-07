package gaulandm.model;

import java.io.Serializable;

/**
 * Responsible for handling user
 */
public class User implements Serializable {
    private String name;

    /**
     * Initializes user with the appropriate name
     * @param name the name to be set
     */
    public User(String name) {
        this.name = name;
    }

    /**
     * Check if user operator
     * @return true if user operator
     */
    public boolean isOperator() {
        return name.equals("gaulandm");
    }

    /**
     * Sets the name for the user
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the user
     * @return the name of the user
     */
    public String getName() {
        return name;
    }

}
