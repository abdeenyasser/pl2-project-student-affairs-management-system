package gui;

import main.AppData;
import model.User;

import javax.swing.*;
import java.awt.BorderLayout;

/** Every user can update his own name, email and phone (but not the ID). */
public class ProfilePanel extends BasePanel {

    private final JTextField idField = new JTextField(20);
    private final JTextField nameField = new JTextField(20);
    private final JTextField emailField = new JTextField(20);
    private final JTextField phoneField = new JTextField(20);

    public ProfilePanel(AppData data, User user) {
        super(data, user);
        idField.setEditable(false);
        add(Ui.row(Ui.form("ID:", idField, "Name:", nameField, "Email:", emailField, "Phone:", phoneField)),
                BorderLayout.NORTH);
        add(Ui.row(Ui.button("Save", e -> saveProfile())), BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        idField.setText(user.getId());
        nameField.setText(user.getName());
        emailField.setText(user.getEmail());
        phoneField.setText(user.getPhone());
    }

    private void saveProfile() {
        if (!user.updateProfile(Ui.text(nameField), Ui.text(emailField), Ui.text(phoneField))) {
            Ui.error(this, "The name cannot be empty.");
            return;
        }
        save();
        Ui.info(this, "Profile saved.");
    }
}
