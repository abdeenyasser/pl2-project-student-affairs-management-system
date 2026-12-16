package gui;

import main.AppData;
import model.Course;
import model.Instructor;
import model.Registration;
import model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/** Instructor: record the attendance of one class (a date) of one of his courses. */
public class AttendancePanel extends BasePanel {

    private final JComboBox<Course> courseBox = new JComboBox<>();
    private final JTextField dateField = new JTextField(LocalDate.now().toString(), 10);

    // the third column is a check box that the instructor can click
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"Student ID", "Student Name", "Present"}, 0) {
        @Override
        public Class<?> getColumnClass(int column) {
            return column == 2 ? Boolean.class : String.class;
        }

        @Override
        public boolean isCellEditable(int row, int column) {
            return column == 2;
        }
    };
    private final JTable table = new JTable(model);

    public AttendancePanel(AppData data, User user) {
        super(data, user);
        add(Ui.row("Course:", courseBox, "Date (yyyy-mm-dd):", dateField,
                Ui.button("Load Class", e -> showStudents()), Ui.button("Save Attendance", e -> saveAttendance())),
                BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        courseBox.addActionListener(e -> showStudents());
    }

    @Override
    public void refresh() {
        Ui.fill(courseBox, data.courses.listCoursesOf((Instructor) user));   // only his own courses
        showStudents();
    }

    /** The date in the text field, or null if it is not valid. */
    private LocalDate readDate() {
        try {
            return LocalDate.parse(Ui.text(dateField));
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    private void showStudents() {
        model.setRowCount(0);
        Course c = (Course) courseBox.getSelectedItem();
        LocalDate date = readDate();
        if (c == null || date == null) {
            return;
        }
        for (Registration r : data.registrations.getCourseRegistrations(c.getCode())) {
            model.addRow(new Object[]{r.getStudent().getId(), r.getStudent().getName(),
                    data.attendance.find(r.getStudent().getId(), c.getCode(), date) == null
                            || data.attendance.find(r.getStudent().getId(), c.getCode(), date).isPresent()});
        }
    }

    private void saveAttendance() {
        Course c = (Course) courseBox.getSelectedItem();
        LocalDate date = readDate();
        if (c == null || date == null) {
            Ui.error(this, "Choose a course and enter a valid date like 2027-03-25.");
            return;
        }
        if (table.isEditing()) {
            table.getCellEditor().stopCellEditing();
        }
        for (int row = 0; row < model.getRowCount(); row++) {
            data.attendance.recordAttendance(data.students.findById((String) model.getValueAt(row, 0)), c, date,
                    (Boolean) model.getValueAt(row, 2));
        }
        save();
        Ui.info(this, "Attendance saved for " + date + ".");
    }
}
