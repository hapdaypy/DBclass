package porsche;

import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import porsche.ui.LoginFrame;

public class Main {

    public static void main(String[] args) {
        setSystemLookAndFeel();
        LoginFrame.showLoginFrame();
    }

    private static void setSystemLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException
                | UnsupportedLookAndFeelException e) {
            System.out.println("System look and feel could not be loaded.");
        }
    }
}
