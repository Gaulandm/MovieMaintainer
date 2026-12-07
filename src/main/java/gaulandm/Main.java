package gaulandm;

import javax.swing.*;

/**
 * Entry point of the program
 */
public class Main {
    static void main() {
        SwingUtilities.invokeLater(() -> {
            try {
                new Controller();
            } catch (Exception e) {
                System.out.println("Error occurred!");
            }
        });
    }
}
