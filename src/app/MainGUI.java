package app;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import ui.GameUI;

/**
 * Entry point for the Swing GUI version of Tic Tac Toe.
 */
public class MainGUI {

    public static void main(String[] args) {
        // Use system look-and-feel for native window decorations
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            GameUI ui = new GameUI(3);
            ui.setVisible(true);
        });
    }
}
