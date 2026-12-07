package gaulandm.view;

import gaulandm.view.tableModel.MovieTableModel;

import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

public class CheckBoxRenderer implements TableCellRenderer {

    JCheckBox checkbox;

    public CheckBoxRenderer() {
        checkbox = new JCheckBox();
        checkbox.setHorizontalAlignment(SwingConstants.CENTER);
        checkbox.setBorderPainted(true);
        checkbox.setOpaque(true);
    }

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

        checkbox.setForeground(isSelected ? table.getSelectionForeground() : table.getForeground());
        checkbox.setBorder(hasFocus ? UIManager.getBorder("Table.focusCellHighlightBorder") : BorderFactory.createEmptyBorder(1, 1,1 ,1));

        return checkbox;
    }
}
