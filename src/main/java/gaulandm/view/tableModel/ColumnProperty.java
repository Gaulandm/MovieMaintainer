package gaulandm.view.tableModel;

import javax.swing.*;

public interface ColumnProperty {

    String getTitle();

    boolean isEditable();

    Class<?> getType();

    Object getObject(int rowIndex);

    void setObject(Object value, int rowIndex);

    JFormattedTextField getField(int rowIndex);

    JFormattedTextField getField();
}
