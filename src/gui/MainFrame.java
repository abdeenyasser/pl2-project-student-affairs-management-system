package gui;

import main.AppData;
import model.User;

import javax.swing.*;
import java.awt.BorderLayout;

/** The main window. A tab is added ONLY if the logged-in user has the permission for it (access control). */
public class MainFrame extends JFrame {

    private final JTabbedPane tabs = new JTabbedPane();

    public MainFrame(AppData data, User user) {
        super("Student Affairs Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel top = new JPanel(new BorderLayout());
        top.add(new JLabel("  Welcome, " + user.getName() + " (" + user.getRole() + ")"), BorderLayout.WEST);
        top.add(Ui.button("Logout", e -> {
            data.users.logout();
            dispose();
            new LoginFrame(data).setVisible(true);
        }), BorderLayout.EAST);

        if (user.hasPermission(User.MANAGE_STUDENTS)) tabs.addTab("Students", new StudentsPanel(data, user));
        if (user.hasPermission(User.MANAGE_DEPARTMENTS)) tabs.addTab("Departments", new DepartmentsPanel(data, user));
        if (user.hasPermission(User.MANAGE_COURSES)) tabs.addTab("Courses", new CoursesPanel(data, user));
        if (user.hasPermission(User.REGISTER_COURSES)) tabs.addTab("Registration", new RegistrationPanel(data, user));
        if (user.hasPermission(User.ENTER_GRADES)) tabs.addTab("Grades", new GradesPanel(data, user));
        if (user.hasPermission(User.RECORD_ATTENDANCE)) tabs.addTab("Attendance", new AttendancePanel(data, user));
        if (user.hasPermission(User.VIEW_HISTORY) || user.hasPermission(User.VIEW_OWN_HISTORY)) {
            tabs.addTab("Academic History", new HistoryPanel(data, user));
        }
        if (user.hasPermission(User.VIEW_REPORTS)) tabs.addTab("Reports", new ReportsPanel(data, user));
        tabs.addTab("My Profile", new ProfilePanel(data, user));

        tabs.addChangeListener(e -> ((BasePanel) tabs.getSelectedComponent()).refresh());
        ((BasePanel) tabs.getSelectedComponent()).refresh();

        add(top, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
        setSize(1000, 520);
        setLocationRelativeTo(null);
    }
}
