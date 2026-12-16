package gui;

import main.AppData;
import manager.RegistrationManager;
import model.Course;
import model.Registration;
import model.Student;
import model.User;

import javax.swing.*;
import java.awt.BorderLayout;
import java.util.Collections;

/** Register / drop courses. The admin chooses the student, a student works only on himself. */
public class RegistrationPanel extends BasePanel {

    private final JComboBox<Student> studentBox = new JComboBox<>();
    private final JComboBox<Course> courseBox = new JComboBox<>();
    private final JTextField semesterField = new JTextField("Spring 2027", 10);
    private final JTable table = Ui.table("Course Code", "Title", "Semester");

    public RegistrationPanel(AppData data, User user) {
        super(data, user);
        add(Ui.row("Student:", studentBox, "Course:", courseBox, "Semester:", semesterField,
                Ui.button("Register", e -> register()), Ui.button("Drop", e -> drop())), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        studentBox.addActionListener(e -> showRegistrations());
    }

    @Override
    public void refresh() {
        boolean isStudent = user instanceof Student;
        Ui.fill(studentBox, isStudent ? Collections.singletonList((Student) user) : data.students.listStudents());
        studentBox.setEnabled(!isStudent);
        Ui.fill(courseBox, data.courses.listCourses());
        showRegistrations();
    }

    private void showRegistrations() {
        Ui.clear(table);
        Student s = (Student) studentBox.getSelectedItem();
        if (s != null) {
            for (Registration r : data.registrations.getStudentCourses(s.getId())) {
                Ui.addRow(table, r.getCourse().getCode(), r.getCourse().getTitle(), r.getSemester());
            }
        }
    }

    private void register() {
        String result = data.registrations.registerCourse((Student) studentBox.getSelectedItem(),
                (Course) courseBox.getSelectedItem(), Ui.text(semesterField));
        if (result.equals(RegistrationManager.OK)) {
            save();
            showRegistrations();
        } else {
            Ui.error(this, result);   // the reason: duplicate / prerequisites / capacity
        }
    }

    private void drop() {
        Student s = (Student) studentBox.getSelectedItem();
        String code = Ui.selected(table, 0);
        if (s == null || code == null) {
            Ui.error(this, "Select a course from the table first.");
            return;
        }
        data.registrations.dropCourse(s.getId(), code);
        save();
        showRegistrations();
    }
}
