package gaulandm.view;



import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

/**
 * Responsible for rendering the buttons appropriately
 */
public class ButtonRenderer implements TableCellRenderer {
    JButton button;

    /**
     * Initializes the default values of the button
     */
    public ButtonRenderer() {
        this.button = new JButton();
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

        String name = (String)value;
        button.setText(name);

        return button;
    }
}
