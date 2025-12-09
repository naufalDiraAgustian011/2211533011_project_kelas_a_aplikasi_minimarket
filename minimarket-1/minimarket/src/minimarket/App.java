package minimarket;

import javax.swing.SwingUtilities;
import minimarket.ui.LoginFrame;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}