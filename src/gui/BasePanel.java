package gui;

import main.AppData;
import model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;

/** Parent of all tabs: gives each tab the data and the logged-in user. */
public abstract class BasePanel extends JPanel {

    protected final AppData data;
    protected final User user;

    protected BasePanel(AppData data, User user) {
        super(new BorderLayout(8, 8));
        this.data = data;
        this.user = user;
        setBorder(new EmptyBorder(10, 10, 10, 10));
    }

    /** Called every time the tab is opened, so it shows the newest data. */
    public abstract void refresh();

    /** Writes everything to the files. */
    protected void save() {
        try {
            data.save();
        } catch (RuntimeException e) {
            Ui.error(this, "Could not save the data: " + e.getMessage());
        }
    }
}
