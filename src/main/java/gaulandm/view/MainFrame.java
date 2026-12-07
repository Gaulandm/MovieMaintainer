package gaulandm.view;

import javax.swing.*;
import java.awt.*;

/**
 * Necessary for the whole gui
 */
public class MainFrame extends JFrame {
    private final MovieTable table;
    private final MenuPanel menu;

    /**
     * Initializes the frame
     * @param title the title of the frame
     * @param table the table for the movies
     * @param menu the menu we can navigate in
     */
    public MainFrame(String title, MovieTable table, MenuPanel menu) {
        super(title);
        this.table = table;
        this.menu = menu;
        menu.setTitle(title);
        menu.setPreferredSize(new Dimension(300, 200));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
    }

    /**
     * Shows our whole application
     */
    public void enableFrame() {
        setVisible(true);
    }

    /**
     * Updates changes made since then to gui
     */
    private void refreshFrame() {
        pack();
        repaint();
    }

    /**
     * Shows the movie table plane
     */
    public void showMovieTable() {
        setContentPane(table);
        refreshFrame();
    }

    /**
     * Shows the menu pane
     */
    public void showMenu() {
        setContentPane(menu);
        refreshFrame();
    }
}
