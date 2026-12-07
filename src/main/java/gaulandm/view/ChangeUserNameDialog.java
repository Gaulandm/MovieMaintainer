package gaulandm.view;

import javax.swing.*;
import javax.swing.text.DefaultFormatter;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Creates the gui to have the user the ability to change username
 */
public class ChangeUserNameDialog extends JDialog {

    private final JTextField field;

    /**
     * Initializes the dialog's default values
     * @param frame the dialog will be relative to this
     * @param listener this what buttons of the dialog will listen
     */
    public ChangeUserNameDialog(JFrame frame, ActionListener listener) {
        super(frame, true);
        setTitle("Set Name");

        setPreferredSize(new Dimension(300,300));

        setLayout(new BorderLayout());
        JPanel all = new JPanel(new GridLayout(0, 2));

        DefaultFormatter formatter = new DefaultFormatter();
        formatter.setOverwriteMode(false);

        this.field = new JFormattedTextField(formatter);
        field.setPreferredSize(new Dimension(100, 20));

        JLabel label = new JLabel("New username:");

        label.setLabelFor(field);

        JButton submit = new JButton("Submit");
        submit.setActionCommand("submitUser");
        submit.addActionListener(listener);

        all.add(label);
        all.add(field);
        add(all, BorderLayout.NORTH);
        add(submit, BorderLayout.PAGE_END);

        pack();
    }

    /**
     * Opens or closes the dialog
     * @param visibility true if opens
     */
    public void setVisibility(boolean visibility) {
        setVisible(visibility);
    }

    /**
     * Gets the content of the field
     * @return the value of the field
     */
    public String getContent() {
        return field.getText();
    }

    /**
     * Sets the field to the appropriate value
     * @param value the text the field will hold
     */
    public void setContent(String value) {
        field.setText(value);
    }
}
