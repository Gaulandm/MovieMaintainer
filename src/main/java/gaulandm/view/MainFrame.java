package gaulandm.view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private final MovieTable table;
    private final MenuPanel menu;

    public MainFrame(String title, MovieTable table, MenuPanel menu) {
        super(title);
        this.table = table;
        this.menu = menu;
        menu.setTitle(title);
        menu.setPreferredSize(new Dimension(300, 200));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
    }

    public void enableFrame() {
        setVisible(true);
    }

    private void refreshFrame() {
        pack();
        repaint();
    }

    public void showMovieTable() {
        setContentPane(table);
        refreshFrame();
    }

    public void showMenu() {
        setContentPane(menu);
        refreshFrame();
    }
}
