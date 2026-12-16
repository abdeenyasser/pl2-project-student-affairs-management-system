package gui;

import main.AppData;
import model.*;

import javax.swing.*;
import java.awt.BorderLayout;
import java.util.Arrays;
import java.util.List;

/**
 * The reports. The list depends on the permissions of the user:
 * admin = student lists + grade reports, instructor = grade reports + attendance reports.
 */
public class ReportsPanel extends BasePanel {

    private static final String BY_LEVEL = "Students by level";
    private static final String BY_DEPARTMENT = "Students by department";
    private static final String BY_PROGRAM = "Students by program";
    private static final String GRADES = "Course grades and average";
    private static final String ATTENDANCE = "Course attendance summary";

    private final JComboBox<String> reportBox = new JComboBox<>();
    private final JComboBox<Object> paramBox = new JComboBox<>();
    private final JTable table = Ui.table();
    private final JLabel summaryLabel = new JLabel(" ");

    public ReportsPanel(AppData data, User user) {
        super(data, user);
        if (user.hasPermission(User.MANAGE_STUDENTS)) {
            for (String report : new String[]{BY_LEVEL, BY_DEPARTMENT, BY_PROGRAM}) {
                reportBox.addItem(report);
            }
        }
        reportBox.addItem(GRADES);
        if (user.hasPermission(User.RECORD_ATTENDANCE)) {
            reportBox.addItem(ATTENDANCE);
        }

        add(Ui.row("Report:", reportBox, paramBox, Ui.button("Generate", e -> generate())), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(summaryLabel, BorderLayout.SOUTH);
        reportBox.addActionListener(e -> fillParameters());
    }

    @Override
    public void refresh() {
        fillParameters();
    }

    /** Fills the second combo box with the choices of the selected report. */
    private void fillParameters() {
        paramBox.removeAllItems();
        String report = (String) reportBox.getSelectedItem();
        List<?> items = BY_LEVEL.equals(report) ? Arrays.asList(1, 2, 3, 4)
                : BY_DEPARTMENT.equals(report) ? data.departments.listDepartments()
                : BY_PROGRAM.equals(report) ? data.departments.listAllPrograms()
                : user instanceof Instructor ? data.courses.listCoursesOf((Instructor) user)   // his own courses
                : data.courses.listCourses();
        for (Object item : items) {
            paramBox.addItem(item);
        }
    }

    private void generate() {
        String report = (String) reportBox.getSelectedItem();
        Object p = paramBox.getSelectedItem();
        if (p == null) {
            Ui.error(this, "Nothing to report.");
        } else if (report.equals(GRADES)) {
            gradesReport((Course) p);
        } else if (report.equals(ATTENDANCE)) {
            attendanceReport((Course) p);
        } else if (report.equals(BY_LEVEL)) {
            studentsReport(data.students.filterByLevel((Integer) p));
        } else if (report.equals(BY_DEPARTMENT)) {
            studentsReport(data.students.filterByDepartment(((Department) p).getId()));
        } else {
            studentsReport(data.students.filterByProgram(((Program) p).getId()));
        }
    }

    private void studentsReport(List<Student> list) {
        table.setModel(Ui.model("ID", "Name", "Level", "Department", "Program"));
        for (Student s : list) {
            Ui.addRow(table, s.getId(), s.getName(), s.getLevel(), s.getDepartment(), s.getProgram());
        }
        summaryLabel.setText("Number of students: " + list.size());
    }

    private void gradesReport(Course c) {
        table.setModel(Ui.model("Student ID", "Student Name", "Mark", "Status"));
        for (Grade g : data.grades.getGradesByCourse(c.getCode())) {
            Ui.addRow(table, g.getStudent().getId(), g.getStudent().getName(), g.getMark(),
                    g.isPassed() ? "Passed" : "Failed");
        }
        summaryLabel.setText(String.format("Average mark of %s: %.2f", c.getCode(),
                data.grades.calculateCourseAverage(c.getCode())));
    }

    private void attendanceReport(Course c) {
        table.setModel(Ui.model("Student ID", "Student Name", "Attendance %"));
        for (Registration r : data.registrations.getCourseRegistrations(c.getCode())) {
            Ui.addRow(table, r.getStudent().getId(), r.getStudent().getName(),
                    String.format("%.1f%%", data.attendance.getStudentAttendancePercent(r.getStudent().getId(), c.getCode())));
        }
        summaryLabel.setText(String.format("Overall attendance of %s: %.1f%%", c.getCode(),
                data.attendance.getCourseAttendanceSummary(c.getCode())));
    }
}
