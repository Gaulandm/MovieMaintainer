package gaulandm.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.*;

/**
 * Necessary for creating the menu
 */
public class MenuPanel extends JPanel {

    /**
     * Initializes the menu
     */
    public MenuPanel() {
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));

        add(Box.createRigidArea(new Dimension(0, 15)));
    }

    /**
     * Sets the title to the appropriate location
     * @param title the title of the menu
     */
    public void setTitle(String title) {
        JLabel titleLabel = new JLabel(title);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(titleLabel);
    }

    /**
     * Creates options for the menu
     * @param title the title of the button
     * @param listener the listener the button listens to
     */
    public void addMenuOption(String title, ActionListener listener) {
        JButton button = new JButton(title);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(Box.createRigidArea(new Dimension(0, 10)));
        button.setActionCommand(title);
        button.addActionListener(listener);
        add(button);
    }
}
