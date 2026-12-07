package gaulandm.view.tableModel;

import javax.swing.*;

/**
 * The general implementation of a property
 */
public abstract class AbstractColumnProperty implements ColumnProperty {
    private final String title;
    private final boolean editable;
    private final Class<?> type;

    public AbstractColumnProperty(String title, Class<?> type, boolean editable) {
        this.title = title;
        this.type = type;
        this.editable = editable;
    }

    public Class<?> getType() {
        return type;
    }

    public boolean isEditable() {
        return editable;
    }

    @Override
    public String getTitle() {
        return title;
    }

    public abstract Object getObject(int rowIndex);

    public abstract void setObject(Object value, int rowIndex);

    public abstract JFormattedTextField getField(int rowIndex);

    public abstract JFormattedTextField getField();

}
