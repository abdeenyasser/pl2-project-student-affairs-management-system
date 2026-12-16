package gui;

import main.AppData;
import model.Course;
import model.Grade;
import model.Instructor;
import model.Registration;
import model.User;

import javax.swing.*;
import java.awt.BorderLayout;

/** Instructor: enter and update the marks of the students registered in his courses. */
public class GradesPanel extends BasePanel {

    private final JComboBox<Course> courseBox = new JComboBox<>();
    private final JTextField markField = new JTextField(6);
    private final JLabel averageLabel = new JLabel(" ");
    private final JTable table = Ui.table("Student ID", "Student Name", "Mark", "Status");

    public GradesPanel(AppData data, User user) {
        super(data, user);
        add(Ui.row("Course:", courseBox, "Mark (0-100) of the selected student:", markField,
                Ui.button("Save Mark", e -> saveMark())), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(averageLabel, BorderLayout.SOUTH);

        courseBox.addActionListener(e -> showStudents());
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && Ui.selected(table, 2) != null) {
                markField.setText(Ui.selected(table, 2));
            }
        });
    }

    @Override
    public void refresh() {
        Ui.fill(courseBox, data.courses.listCoursesOf((Instructor) user));   // only his own courses
        showStudents();
    }

    private void showStudents() {
        Ui.clear(table);
        markField.setText("");
        Course c = (Course) courseBox.getSelectedItem();
        if (c == null) {
            return;
        }
        for (Registration r : data.registrations.getCourseRegistrations(c.getCode())) {
            Grade g = data.grades.findGrade(r.getStudent().getId(), c.getCode());
            Ui.addRow(table, r.getStudent().getId(), r.getStudent().getName(), g == null ? "" : g.getMark(),
                    g == null ? "No mark yet" : (g.isPassed() ? "Passed" : "Failed"));
        }
        averageLabel.setText(String.format("Course average: %.2f", data.grades.calculateCourseAverage(c.getCode())));
    }

    private void saveMark() {
        Course c = (Course) courseBox.getSelectedItem();
        String studentId = Ui.selected(table, 0);
        if (c == null || studentId == null) {
            Ui.error(this, "Select a student from the table first.");
            return;
        }
        try {
            double mark = Double.parseDouble(Ui.text(markField));
            if (mark < 0 || mark > 100) {
                throw new NumberFormatException();
            }
            data.grades.saveGrade(data.students.findById(studentId), c, mark);
            save();
            showStudents();
        } catch (NumberFormatException e) {
            Ui.error(this, "The mark must be a number between 0 and 100.");
        }
    }
}
