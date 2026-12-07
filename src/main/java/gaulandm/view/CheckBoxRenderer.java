package gaulandm.view;

import gaulandm.view.tableModel.MovieTableModel;

import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

/**
 * Responsible for rendering checkbox red if no more users can register for that specific movie
 */
public class CheckBoxRenderer implements TableCellRenderer {

    JCheckBox checkbox;

    /**
     * Initializes the default values of checkbox
     */
    public CheckBoxRenderer() {
        checkbox = new JCheckBox();
        checkbox.setHorizontalAlignment(SwingConstants.CENTER);

    }

    /**
     * Gets the data value and renders it in accordance the method
     * @param table the table of the cell
     * @param value the data
     * @param isSelected whether cell is selected
     * @param hasFocus whether cell is focused
     * @param row the cell's vertical index
     * @param column the cell's horizontal index
     * @return the component that will be rendered
     */
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        boolean registered = (boolean)value;

        int actualRow = table.convertRowIndexToModel(row);
        boolean full = ((MovieTableModel)(table.getModel())).isFull(actualRow);
        checkbox.setSelected(registered);
        checkbox.setEnabled(!full);

        if (full) {
            checkbox.setBackground(Color.red);
        } else if (isSelected) {
            checkbox.setBackground(table.getSelectionBackground());
        } else {
            checkbox.setBackground(table.getBackground());
        }

        return checkbox;
    }
}
