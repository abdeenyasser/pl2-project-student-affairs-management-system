package gui;

import main.AppData;
import model.Department;
import model.Program;
import model.Student;
import model.User;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/** Admin: add, update, delete, list and search students. */
public class StudentsPanel extends BasePanel {

    private final JTextField idField = new JTextField(), nameField = new JTextField(), emailField = new JTextField(),
            phoneField = new JTextField(), usernameField = new JTextField(), passwordField = new JTextField(),
            searchField = new JTextField(15);
    private final JComboBox<Integer> levelBox = new JComboBox<>(new Integer[]{1, 2, 3, 4});
    private final JComboBox<Department> deptBox = new JComboBox<>();
    private final JComboBox<Program> programBox = new JComboBox<>();
    private final JTable table = Ui.table("ID", "Name", "Email", "Phone", "Username", "Level", "Department", "Program");

    public StudentsPanel(AppData data, User user) {
        super(data, user);
        JPanel right = new JPanel(new BorderLayout());
        right.setPreferredSize(new Dimension(300, 0));
        right.add(Ui.form("ID:", idField, "Name:", nameField, "Email:", emailField, "Phone:", phoneField,
                "Username:", usernameField, "Password:", passwordField, "Level:", levelBox,
                "Department:", deptBox, "Program:", programBox), BorderLayout.NORTH);
        right.add(Ui.row(Ui.button("Add", e -> addStudent()), Ui.button("Update", e -> updateStudent()),
                Ui.button("Delete", e -> deleteStudent())), BorderLayout.CENTER);

        add(Ui.row("Search by ID or name:", searchField,
                Ui.button("Search", e -> showStudents(data.students.searchByName(Ui.text(searchField))))), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(right, BorderLayout.EAST);

        deptBox.addActionListener(e -> fillPrograms());
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showSelected();
            }
        });
    }

    @Override
    public void refresh() {
        Ui.fill(deptBox, data.departments.listDepartments());
        fillPrograms();
        showStudents(data.students.listStudents());
    }

    private void fillPrograms() {
        programBox.removeAllItems();
        Department d = (Department) deptBox.getSelectedItem();
        if (d != null) {
            for (Program p : d.getPrograms()) {
                programBox.addItem(p);
            }
        }
    }

    private void showStudents(List<Student> list) {
        Ui.clear(table);
        for (Student s : list) {
            Ui.addRow(table, s.getId(), s.getName(), s.getEmail(), s.getPhone(), s.getUsername(), s.getLevel(),
                    s.getDepartment(), s.getProgram());
        }
    }

    /** Copies the selected student into the form. */
    private void showSelected() {
        Student s = data.students.findById(Ui.selected(table, 0));
        if (s != null) {
            idField.setText(s.getId());
            nameField.setText(s.getName());
            emailField.setText(s.getEmail());
            phoneField.setText(s.getPhone());
            usernameField.setText(s.getUsername());
            passwordField.setText(s.getPassword());
            levelBox.setSelectedItem(s.getLevel());
            deptBox.setSelectedItem(s.getDepartment());   // this refills the programs
            programBox.setSelectedItem(s.getProgram());
        }
    }

    /** Reads the form. Returns null (after an error message) if something is missing. */
    private Student readForm() {
        Department d = (Department) deptBox.getSelectedItem();
        if (Ui.text(idField).isEmpty() || Ui.text(nameField).isEmpty() || Ui.text(usernameField).isEmpty()
                || Ui.text(passwordField).isEmpty() || d == null) {
            Ui.error(this, "ID, name, username, password and department are required.");
            return null;
        }
        return new Student(Ui.text(idField), Ui.text(nameField), Ui.text(emailField), Ui.text(phoneField),
                Ui.text(usernameField), Ui.text(passwordField), (Integer) levelBox.getSelectedItem(), d,
                (Program) programBox.getSelectedItem());
    }

    private void addStudent() {
        Student s = readForm();
        if (s == null) {
            return;
        }
        if (!data.students.addStudent(s)) {
            Ui.error(this, "A user with the same ID or username already exists.");
            return;
        }
        save();
        showStudents(data.students.listStudents());
    }

    private void updateStudent() {
        Student s = readForm();
        if (s == null) {
            return;
        }
        if (!data.students.updateStudent(s)) {
            Ui.error(this, "Update failed: select an existing student (the ID cannot change) "
                    + "and use a username that is not taken.");
            return;
        }
        save();
        showStudents(data.students.listStudents());
    }

    private void deleteStudent() {
        String id = Ui.selected(table, 0);
        if (id == null) {
            Ui.error(this, "Select a student from the table first.");
        } else if (Ui.confirm(this, "Delete student " + id + " with his registrations, grades and attendance?")) {
            data.registrations.removeByStudent(id);
            data.grades.removeByStudent(id);
            data.attendance.removeByStudent(id);
            data.students.deleteStudent(id);
            save();
            showStudents(data.students.listStudents());
        }
    }
}
