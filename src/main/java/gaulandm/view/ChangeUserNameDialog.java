package gaulandm.view;

import javax.swing.*;
import javax.swing.text.DefaultFormatter;
import java.awt.*;
import java.awt.event.ActionListener;

public class ChangeUserNameDialog extends JDialog {

    private final JTextField field;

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

    public void setVisibility(boolean visibility) {
        setVisible(visibility);
    }

    public String getContent() {
        return field.getText();
    }


    public void setContent(String value) {
        field.setText(value);
    }
}
