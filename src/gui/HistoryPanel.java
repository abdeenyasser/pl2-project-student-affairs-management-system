package gui;

import main.AppData;
import model.AcademicHistory;
import model.Attendance;
import model.Grade;
import model.Student;
import model.User;

import javax.swing.*;
import java.awt.*;
import java.util.Collections;

/** Shows the grades and the attendance of a student. A student sees only his own history. */
public class HistoryPanel extends BasePanel {

    private final JComboBox<Student> studentBox = new JComboBox<>();
    private final JLabel averageLabel = new JLabel(" ");
    private final JTable gradesTable = Ui.table("Course", "Mark", "Status");
    private final JTable attendanceTable = Ui.table("Date", "Course", "Attendance");

    public HistoryPanel(AppData data, User user) {
        super(data, user);
        JPanel tables = new JPanel(new GridLayout(1, 2, 10, 10));
        tables.add(new JScrollPane(gradesTable));
        tables.add(new JScrollPane(attendanceTable));

        add(Ui.row("Student:", studentBox, averageLabel), BorderLayout.NORTH);
        add(tables, BorderLayout.CENTER);
        studentBox.addActionListener(e -> showHistory());
    }

    @Override
    public void refresh() {
        boolean canViewAny = user.hasPermission(User.VIEW_HISTORY);
        Ui.fill(studentBox, canViewAny ? data.students.listStudents() : Collections.singletonList((Student) user));
        studentBox.setEnabled(canViewAny);
        showHistory();
    }

    private void showHistory() {
        Ui.clear(gradesTable);
        Ui.clear(attendanceTable);
        averageLabel.setText(" ");
        Student s = (Student) studentBox.getSelectedItem();
        if (s == null) {
            return;
        }
        AcademicHistory h = data.attendance.buildAcademicHistory(s);
        for (Grade g : h.getGrades()) {
            Ui.addRow(gradesTable, g.getCourse(), g.getMark(), g.isPassed() ? "Passed" : "Failed");
        }
        for (Attendance a : h.getAttendanceRecords()) {
            Ui.addRow(attendanceTable, a.getDate(), a.getCourse(), a.isPresent() ? "Present" : "Absent");
        }
        averageLabel.setText(String.format("   Average mark: %.2f", h.getAverageMark()));
    }
}
