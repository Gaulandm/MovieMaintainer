package gaulandm.view.tableModel;

import javax.swing.*;

/**
 * The necessary implementation of the property
 */
public interface ColumnProperty {

    /**
     * Gives the title of the property
     * @return the title
     */
    String getTitle();

    /**
     * Gives whether it is editable explicitly through table
     * @return boolean
     */
    boolean isEditable();

    /**
     * Gets the type of data the property holds
     * @return class
     */
    Class<?> getType();

    /**
     * Returns the data it holds on that specific index
     * @param rowIndex the index of the movie
     * @return the data it holds on the current property
     */
    Object getObject(int rowIndex);

    /**
     * Sets the movie's data with the appropriate value
     * @param value the data it will be set to
     * @param rowIndex the index of the movie
     */
    void setObject(Object value, int rowIndex);

    /**
     * Gets the field with the data it holds on that property on that specific index
     * @param rowIndex the index of the movie
     * @return the field
     */
    JFormattedTextField getField(int rowIndex);

    /**
     * Gets the field with no data on that property
     * @return the field
     */
    JFormattedTextField getField();
}
