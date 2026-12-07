package gaulandm.view;



import javax.swing.*;
import javax.swing.table.TableCellEditor;
import java.awt.*;
import java.awt.event.ActionListener;


public class ButtonEditor extends AbstractCellEditor implements TableCellEditor {
    private final JButton button;

    public ButtonEditor(ActionListener listener) {
        this.button = new JButton();
        button.addActionListener(e -> {
            fireEditingCanceled();
            listener.actionPerformed(e);
        });
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        String buttValue = (String) value;
        int actualRow = table.convertRowIndexToModel(row);


        button.setText(buttValue);
        button.setActionCommand(buttValue + "|" + actualRow);
        fireEditingStopped();

        return button;
    }

    @Override
    public Object getCellEditorValue() {
        return button;
    }

}
