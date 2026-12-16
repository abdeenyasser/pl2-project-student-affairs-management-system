package main;

import gui.LoginFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) throws Exception {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        AppData data = new AppData();
        data.load();
        SwingUtilities.invokeLater(() -> new LoginFrame(data).setVisible(true));
    }
}
