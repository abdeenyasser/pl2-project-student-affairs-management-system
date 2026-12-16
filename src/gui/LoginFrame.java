package gui;

import main.AppData;
import model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;

public class LoginFrame extends JFrame {

    private final JTextField usernameField = new JTextField(15);
    private final JPasswordField passwordField = new JPasswordField(15);

    public LoginFrame(AppData data) {
        super("Student Affairs Management System - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton loginButton = Ui.button("Login", e -> {
            User user = data.users.login(Ui.text(usernameField), new String(passwordField.getPassword()));
            if (user == null) {
                Ui.error(this, "Wrong username or password.");
                return;
            }
            new MainFrame(data, user).setVisible(true);
            dispose();
        });
        getRootPane().setDefaultButton(loginButton);   // the Enter key = login

        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(new EmptyBorder(15, 15, 15, 15));
        content.add(Ui.form("Username:", usernameField, "Password:", passwordField), BorderLayout.CENTER);
        content.add(loginButton, BorderLayout.SOUTH);
        setContentPane(content);
        pack();
        setLocationRelativeTo(null);
    }
}
