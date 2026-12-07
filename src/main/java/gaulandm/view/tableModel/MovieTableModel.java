package gaulandm.view.tableModel;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.util.*;

import static gaulandm.view.TextFieldCreator.*;

/**
 * Responsible for helping MovieTable getting the appropriate data
 */
public class MovieTableModel extends AbstractTableModel {

    private final MovieDataProvider provider;
    private final List<ColumnProperty> properties;

    /**
     * Initializes the default values of the model
     * @param provider interface to get the data from the model
     */
    public MovieTableModel(MovieDataProvider provider) {
        this.provider = provider;
        this.properties = new ArrayList<>();

        init();

    }

    /**
     * Initializes the properties
     */
    public void init() {
        properties.add(new ReadOnlyProperty("Title", String.class) {
           @Override
           public Object getObject(int rowIndex) {
               return provider.getTitle(rowIndex);
           }
        });

        properties.add(new ReadOnlyProperty("Room", String.class) {

            @Override
            public Object getObject(int rowIndex) {
                return provider.getRoom(rowIndex);
            }
        });

        properties.add(new ReadOnlyProperty("Date", Date.class) {

            @Override
            public Object getObject(int rowIndex) {
                return provider.getDate(rowIndex);
            }

            @Override
            public JFormattedTextField getField(int rowIndex) {
                return createDateField((Date)getObject(rowIndex));
            }

            public JFormattedTextField getField() {
                return createDateField(null);
            }
        });

        properties.add(new ReadOnlyProperty("Registered Users", String.class) {

            @Override
            public Object getObject(int rowIndex) {
                return provider.getRegisteredUsers(rowIndex) + "/" + provider.getMaxUsers(rowIndex);
            }

            @Override
            public JFormattedTextField getField(int rowIndex) {
                return createIntField(provider.getMaxUsers(rowIndex));
            }

            @Override
            public JFormattedTextField getField() {
                return createIntField(null);
            }
        });

        properties.add(new AbstractColumnProperty("Register", Boolean.class, true) {
            @Override
            public Object getObject(int rowIndex) {
                return provider.isRegistered(rowIndex);
            }

            @Override
            public void setObject(Object value, int rowIndex) {
                provider.setRegistered(rowIndex, (boolean)value);
            }

            @Override
            public JFormattedTextField getField(int rowIndex) {
                return null;
            }

            @Override
            public JFormattedTextField getField() {
                return null;
            }
        });

        properties.add(new ButtonProperty("Update"));
        properties.add(new ButtonProperty("See Users"));
        properties.add(new ButtonProperty("Remove"));
    }

    /**
     * Returns the column which is the registered property
     * @return the index of the column
     */
    public int getRegisteredColumn() {
        for (int i = 0; i < properties.size(); i++) {
            if (properties.get(i).getTitle().equals("Register")) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Gets if movie is full of users and others can't register
     * @param rowIndex the index of the movie
     * @return whether the movie is full
     */
    public boolean isFull(int rowIndex) {
        return provider.getRegisteredUsers(rowIndex) == provider.getMaxUsers(rowIndex);
    }

    /**
     * Returns all the fields of the properties that have one with data
     * @param rowIndex the movie that will be used for data
     * @return the fields
     */
    public List<JFormattedTextField> getFields(int rowIndex) {
        List<JFormattedTextField> fields = new ArrayList<>();

        for (ColumnProperty prop : properties) {
            JFormattedTextField field = prop.getField(rowIndex);

            if (field != null) {
                fields.add(field);
            }
        }

        return fields;
    }

    /**
     * Returns all the fields of the properties that have one without data
     * @return the fields
     */
    public List<JFormattedTextField> getFields() {
        List<JFormattedTextField> fields = new ArrayList<>();

        for (ColumnProperty prop : properties) {
            JFormattedTextField field = prop.getField();

            if (field != null) {
                fields.add(field);
            }
        }

        return fields;
    }

    /**
     * Returns all the titles of the properties
     * @return titles list
     */
    public List<String> getTitles() {
        List<String> titles = new ArrayList<>();

        for (ColumnProperty prop : properties) {
            titles.add(prop.getTitle());
        }

        return titles;
    }

    /**
     * Makes the operator columns visible or not depending on the parameter
     * @param visible whether the operator columns should be visible
     */
    public void setOperatorColumnsVisible(boolean visible) {
        properties.removeIf(p -> p instanceof ButtonProperty);
        if (visible) {
            properties.add(new ButtonProperty("Update"));
            properties.add(new ButtonProperty("See Users"));
            properties.add(new ButtonProperty("Remove"));
        }
        fireTableStructureChanged();
    }

    /**
     * Returns if the specified cell is editable
     * @param row the cell's vertical index
     * @param col the cell's horizontal index
     * @return boolean true if editable
     */
    @Override
    public boolean isCellEditable(int row, int col) {
        return properties.get(col).isEditable();
    }

    /**
     * Returns the type of property
     * @param col the index of the property
     * @return class type of the property
     */
    @Override
    public Class<?> getColumnClass(int col) {
        return properties.get(col).getType();
    }

    /**
     * Returns the property name of the column
     * @param col the index of the property
     * @return the title of the property
     */
    @Override
    public String getColumnName(int col) {
        return properties.get(col).getTitle();
    }

    /**
     * Returns the amount of movies
     * @return movie count
     */
    @Override
    public int getRowCount() {
        return provider.getRowCount();
    }

    /**
     * Returns the count of te properties
     * @return property count
     */
    @Override
    public int getColumnCount() {
        return properties.size();
    }

    /**
     * Returns the appropriate data in the specified index
     * @param rowIndex the cell's vertical index
     * @param columnIndex the cell's horizontal index
     * @return the object data it should contain
     */
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return properties.get(columnIndex).getObject(rowIndex);
    }

    /**
     * Sets the data to the appropriate value
     * @param value the new data
     * @param rowIndex the cell's vertical index
     * @param columnIndex the cell's horizontal index
     */
    @Override
    public void setValueAt(Object value, int rowIndex, int columnIndex) {
        properties.get(columnIndex).setObject(value, rowIndex);
        fireTableDataChanged();
    }
}
