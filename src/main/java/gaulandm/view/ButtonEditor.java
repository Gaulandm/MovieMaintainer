package gaulandm.view;



import javax.swing.*;
import javax.swing.table.TableCellEditor;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Responsible for listening for the actions made by buttons in table
 */
public class ButtonEditor extends AbstractCellEditor implements TableCellEditor {
    private final JButton button;

    /**
     * Initializes the default listeners for buttons (Necessary for clearing the remove button also when removing a movie)
     * @param listener the listener the buttons will listen to
     */
    public ButtonEditor(ActionListener listener) {
        this.button = new JButton();
        button.addActionListener(e -> {
            fireEditingCanceled();
            listener.actionPerformed(e);
        });
    }

    /**
     * Changes the cell's data if action is done on one of the buttons
     * @param table the table of the cell
     * @param value the data
     * @param isSelected whether cell is selected
     * @param row the cell's vertical index
     * @param column the cell's horizontal index
     * @return the component that will be firing action
     */
    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        String buttValue = (String) value;
        int actualRow = table.convertRowIndexToModel(row);


        button.setText(buttValue);
        button.setActionCommand(buttValue + "|" + actualRow);
        fireEditingStopped();

        return button;
    }

    /**
     * Gets the value of the cell when it is being edited
     * @return the button
     */
    @Override
    public Object getCellEditorValue() {
        return button;
    }

}
