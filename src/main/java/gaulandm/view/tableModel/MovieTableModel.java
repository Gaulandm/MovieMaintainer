package gaulandm.view.tableModel;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.util.*;

import static gaulandm.view.TextFieldCreator.*;

public class MovieTableModel extends AbstractTableModel {

    private final MovieDataProvider provider;
    private final List<ColumnProperty> properties;

    public MovieTableModel(MovieDataProvider provider) {
        this.provider = provider;
        this.properties = new ArrayList<>();

        init();

    }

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

    public int getRegisteredColumn() {
        for (int i = 0; i < properties.size(); i++) {
            if (properties.get(i).getTitle().equals("Register")) {
                return i;
            }
        }
        return -1;
    }

    public boolean isFull(int rowIndex) {
        return provider.getRegisteredUsers(rowIndex) == provider.getMaxUsers(rowIndex);
    }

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

    public List<String> getTitles() {
        List<String> titles = new ArrayList<>();

        for (ColumnProperty prop : properties) {
            titles.add(prop.getTitle());
        }

        return titles;
    }

    public void setOperatorColumnsVisible(boolean visible) {
        properties.removeIf(p -> p instanceof ButtonProperty);
        if (visible) {
            properties.add(new ButtonProperty("Update"));
            properties.add(new ButtonProperty("See Users"));
            properties.add(new ButtonProperty("Remove"));
        }
        fireTableStructureChanged();
    }

    @Override
    public boolean isCellEditable(int row, int col) {
        return properties.get(col).isEditable();
    }

    @Override
    public Class<?> getColumnClass(int col) {
        return properties.get(col).getType();
    }

    @Override
    public String getColumnName(int col) {
        return properties.get(col).getTitle();
    }

    @Override
    public int getRowCount() {
        return provider.getRowCount();
    }

    @Override
    public int getColumnCount() {
        return properties.size();
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return properties.get(columnIndex).getObject(rowIndex);
    }

    @Override
    public void setValueAt(Object value, int rowIndex, int columnIndex) {
        properties.get(columnIndex).setObject(value, rowIndex);
        fireTableDataChanged();
    }
}
