package gaulandm.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;


public class SeeUsersDialog extends JDialog {

    private final JPanel actionsPane;
    private final ActionListener listener;



    public SeeUsersDialog(JFrame frame, ActionListener listener) {
        super(frame, true);
        setPreferredSize(new Dimension(300, 300));
        setTitle("Users of Movie");

        this.listener = listener;
        this.actionsPane = new JPanel();

        JButton back = createBackButton(frame);

        JPanel scrollPane = new JPanel(new BorderLayout());

        actionsPane.setLayout(new GridLayout(0, 2, 10,5));
        scrollPane.add(actionsPane, BorderLayout.NORTH);

        add(new JScrollPane(scrollPane), BorderLayout.CENTER);
        add(back, BorderLayout.SOUTH);

        pack();
    }

    public void setUser(String name, int movieIndex)
    {
        JLabel label = new JLabel(name);
        JButton button = new JButton("Remove");
        button.setActionCommand("removeUser|" + movieIndex + "|" + name);
        button.addActionListener(listener);
        button.setPreferredSize(new Dimension(50, 20));
        label.setLabelFor(button);
        actionsPane.add(label);
        actionsPane.add(button);
    }

    private JButton createBackButton(JFrame frame) {
        setLocationRelativeTo(frame);
        JButton back = new JButton("Back");
        back.setActionCommand("BackSeeUsers");
        back.addActionListener(listener);
        return back;
    }

    public void removeUsers() {
        actionsPane.removeAll();
    }

    public void refreshPane() {
        revalidate();
        repaint();
        pack();
    }

    public void setVisibility(boolean visibility) {
        setVisible(visibility);
    }

}
