package gui;

import main.AppData;
import model.Course;
import model.Department;
import model.Instructor;
import model.User;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/** Admin: add, update, list and search courses. */
public class CoursesPanel extends BasePanel {

    private final JTextField codeField = new JTextField(), titleField = new JTextField(),
            capacityField = new JTextField(), prereqField = new JTextField(), searchField = new JTextField(15);
    private final JComboBox<Department> deptBox = new JComboBox<>();
    private final JComboBox<Instructor> instructorBox = new JComboBox<>();   // the blank item = no instructor
    private final JTable table = Ui.table("Code", "Title", "Department", "Capacity", "Prerequisites", "Instructor");

    public CoursesPanel(AppData data, User user) {
        super(data, user);
        JPanel right = new JPanel(new BorderLayout());
        right.setPreferredSize(new Dimension(300, 0));
        right.add(Ui.form("Code:", codeField, "Title:", titleField, "Department:", deptBox,
                "Capacity:", capacityField, "Prerequisites (comma):", prereqField,
                "Instructor:", instructorBox), BorderLayout.NORTH);
        right.add(Ui.row(Ui.button("Add", e -> addCourse()), Ui.button("Update", e -> updateCourse())),
                BorderLayout.CENTER);

        add(Ui.row("Search by code or title:", searchField,
                Ui.button("Search", e -> showCourses(data.courses.searchCourse(Ui.text(searchField))))), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(right, BorderLayout.EAST);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showSelected();
            }
        });
    }

    @Override
    public void refresh() {
        Ui.fill(deptBox, data.departments.listDepartments());
        List<Instructor> instructors = new ArrayList<>();
        instructors.add(null);
        instructors.addAll(data.users.listInstructors());
        Ui.fill(instructorBox, instructors);
        showCourses(data.courses.listCourses());
    }

    private void showCourses(List<Course> list) {
        Ui.clear(table);
        for (Course c : list) {
            Ui.addRow(table, c.getCode(), c.getTitle(), c.getDepartment(), c.getCapacity(),
                    String.join(", ", c.getPrerequisites()), data.users.findInstructorOf(c.getCode()));
        }
    }

    /** Copies the selected course into the form. */
    private void showSelected() {
        Course c = data.courses.findByCode(String.valueOf(Ui.selected(table, 0)));
        if (c != null) {
            codeField.setText(c.getCode());
            titleField.setText(c.getTitle());
            deptBox.setSelectedItem(c.getDepartment());
            capacityField.setText(String.valueOf(c.getCapacity()));
            prereqField.setText(String.join(",", c.getPrerequisites()));
            instructorBox.setSelectedItem(data.users.findInstructorOf(c.getCode()));
        }
    }

    /** Reads the form. Returns null (after an error message) if something is wrong. */
    private Course readForm() {
        Department d = (Department) deptBox.getSelectedItem();
        if (Ui.text(codeField).isEmpty() || Ui.text(titleField).isEmpty() || d == null) {
            Ui.error(this, "Code, title and department are required.");
            return null;
        }
        List<String> prerequisites = new ArrayList<>();
        for (String code : Ui.text(prereqField).split(",")) {
            if (!code.trim().isEmpty()) {
                Course p = data.courses.findByCode(code.trim());
                if (p == null || p.getCode().equalsIgnoreCase(Ui.text(codeField))) {
                    Ui.error(this, "Invalid prerequisite: " + code.trim());
                    return null;
                }
                prerequisites.add(p.getCode());
            }
        }
        try {
            int capacity = Integer.parseInt(Ui.text(capacityField));
            if (capacity > 0) {
                return new Course(Ui.text(codeField), Ui.text(titleField), d, capacity, prerequisites);
            }
        } catch (NumberFormatException e) {
            // handled below
        }
        Ui.error(this, "Capacity must be a number greater than 0.");
        return null;
    }

    private void addCourse() {
        Course c = readForm();
        if (c == null) {
            return;
        }
        if (!data.courses.addCourse(c)) {
            Ui.error(this, "A course with this code already exists.");
            return;
        }
        data.users.assignCourse(c.getCode(), (Instructor) instructorBox.getSelectedItem());
        save();
        showCourses(data.courses.listCourses());
    }

    private void updateCourse() {
        Course c = readForm();
        if (c == null) {
            return;
        }
        if (!data.courses.updateCourse(c)) {
            Ui.error(this, "Select an existing course first (the code cannot change).");
            return;
        }
        data.users.assignCourse(c.getCode(), (Instructor) instructorBox.getSelectedItem());
        save();
        showCourses(data.courses.listCourses());
    }
}
