package gaulandm.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Dialog responsible for removing any users from a specific movie
 */
public class SeeUsersDialog extends JDialog {

    private final JPanel actionsPane;
    private final ActionListener listener;


    /**
     * Initializes the default values for dialog
     * @param frame the dialog will be relative to this
     * @param listener this what buttons of the dialog will listen
     */
    public SeeUsersDialog(JFrame frame, ActionListener listener) {
        super(frame, true);
        setLocationRelativeTo(frame);
        setPreferredSize(new Dimension(300, 300));
        setTitle("Users of Movie");

        this.listener = listener;
        this.actionsPane = new JPanel();

        JButton back = createBackButton();

        JPanel scrollPane = new JPanel(new BorderLayout());

        actionsPane.setLayout(new GridLayout(0, 2, 10,5));
        scrollPane.add(actionsPane, BorderLayout.NORTH);

        add(new JScrollPane(scrollPane), BorderLayout.CENTER);
        add(back, BorderLayout.SOUTH);

        pack();
    }

    /**
     * Adds a new user to dialog
     * @param name user's name
     * @param movieIndex the movie index the user is registered to
     */
    public void addUser(String name, int movieIndex)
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

    /**
     * Creates the button for getting back to menu
     * @return the back button
     */
    private JButton createBackButton() {
        JButton back = new JButton("Back");
        back.setActionCommand("BackSeeUsers");
        back.addActionListener(listener);
        return back;
    }

    /**
     * Removes users the dialog has added
     */
    public void removeUsers() {
        actionsPane.removeAll();
    }

    /**
     * Refreshes the dialog to see changes (revalidate is needed for scrollbar)
     */
    public void refreshPane() {
        revalidate();
        repaint();
        pack();
    }

    /**
     * Open or closes the given dialog
     * @param visibility true if open false if not
     */
    public void setVisibility(boolean visibility) {
        setVisible(visibility);
    }

}
