package gaulandm.view.tableModel;

import gaulandm.view.TextFieldCreator;

import javax.swing.*;

/**
 * Properties that are meant to be only changed by update or by nothing
 */
public abstract class ReadOnlyProperty extends AbstractColumnProperty {

    public ReadOnlyProperty(String title, Class<?> type) {
        super(title, type, false);
    }

    @Override
    public abstract Object getObject(int rowIndex);

    @Override
    public void setObject(Object value, int rowIndex) {

    }

    @Override
    public JFormattedTextField getField(int rowIndex) {
        return TextFieldCreator.createTextField((String)getObject(rowIndex));
    }

    @Override
    public JFormattedTextField getField() {
        return TextFieldCreator.createTextField(null);
    }

}
