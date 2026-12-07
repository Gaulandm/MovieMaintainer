package gaulandm.view;



import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

public class ButtonRenderer implements TableCellRenderer {
    JButton button;

    public ButtonRenderer() {
        this.button = new JButton();
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {

        String name = (String)value;
        button.setText(name);

        return button;
    }
}
