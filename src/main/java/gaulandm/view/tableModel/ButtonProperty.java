package gaulandm.view.tableModel;

import javax.swing.*;

/**
 * Properties that hold buttons
 */
public class ButtonProperty extends AbstractColumnProperty {

    public ButtonProperty(String title) {
        super(title, ButtonProperty.class, true);
    }

    @Override
    public Object getObject(int rowIndex) {
        return getTitle();
    }

    @Override
    public void setObject(Object value, int rowIndex) {

    }
    @Override
    public JFormattedTextField getField(int rowIndex) {
        return null;
    }

    @Override
    public JFormattedTextField getField() {
        return null;
    }
}
